//import java.io.FileNotFoundException;
//import java.nio.file.Paths;
import javax.xml.stream.*;
import javax.xml.stream.events.*;
import java.io.*;
import java.nio.file.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Write the path to the file to be processed or \"close\" to end the process:");
            String filePath = scanner.nextLine();
            if (filePath.equals("close")) break;
            Duplicates duplicates = new Duplicates();
            Floors floors = new Floors();
            choiceOfParsing(duplicates, floors, filePath);
            System.out.println("=========================================");
        }
    }

    public static void choiceOfParsing(Duplicates duplicates, Floors floors, String filePath) {
        if (filePath.contains(".csv")) {
            boolean fl = false;
            long start = System.nanoTime();
            fl = parsingCsvFileAndOutput(filePath, duplicates, floors);
            long end = System.nanoTime();
            double durationInMilliseconds = 1.0 * (end - start) / 1000000;
            if (fl) {
                System.out.println("Time for csv file = " + durationInMilliseconds + " milliseconds");
            }
        }
        else if (filePath.contains(".xml")) {
            boolean fl = false;
            long start = System.nanoTime();
            fl = parsingXmlFileAndOutput(filePath, duplicates, floors);
            long end = System.nanoTime();
            double durationInMilliseconds = 1.0 * (end - start) / 1000000;
            if (fl) {
                System.out.println("Time for xml file = " + durationInMilliseconds + "milliseconds");
            }
        }
    }

    public static boolean parsingCsvFileAndOutput(String filePath, Duplicates duplicates, Floors floors) {
        try (Scanner reader = new Scanner(Paths.get(filePath))) {
            boolean readingFirstRowFlag = false;
            String key = null;
            while (reader.hasNextLine()) {
                String row = reader.nextLine();
                if (!readingFirstRowFlag) {
                    readingFirstRowFlag = true;
                    continue;
                }
                if (row.isEmpty()) continue;
                String[] arr = row.split(";");
                String city = arr[0].trim().replace("\"", "");
                String street = arr[1].trim().replace("\"", "");
                String house = arr[2].trim().replace("\"", "");
                String floor = arr[3].trim().replace("\"", "");
                key = city + ";" + street + ";" + house + ";" + floor;
                duplicates.addPlace(key);
                floors.addInformationOfFloors(city, Integer.parseInt(floor));
            }
            reader.close();
            outDuplicates(duplicates);
            System.out.println();
            outFloors(floors);
            return true;
        } catch (IOException e) {
            System.out.println("The file was not found or unavailable: " + filePath);
        }
        return false;
    }

    public static boolean parsingXmlFileAndOutput(String filePath, Duplicates duplicates, Floors floors) {
        try {
            XMLInputFactory factory = XMLInputFactory.newInstance(); //фабрика для создания xml парсеров
            XMLEventReader eventReader = factory.createXMLEventReader(new FileInputStream(filePath));
            while (eventReader.hasNext()) {
                XMLEvent event = eventReader.nextEvent();
                if (event.isStartElement()) {
                    StartElement startElement = event.asStartElement();
                    if ("item".equals(startElement.getName().getLocalPart())) {
                        String city = getAttribute(startElement, "city");
                        String street = getAttribute(startElement, "street");
                        String house = getAttribute(startElement, "house");
                        String floor = getAttribute(startElement, "floor");
                        String key = city + ";" + street + ";" + house + ";" + floor;
                        duplicates.addPlace(key);
                        floors.addInformationOfFloors(city, Integer.parseInt(floor));
                    }
                }
            }
            eventReader.close();
            outDuplicates(duplicates);
            System.out.println();
            outFloors(floors);
            return true;
        } catch (java.io.FileNotFoundException e) {
            System.out.println("File is not present in the specified path: " + e.getMessage());
        } catch (javax.xml.stream.XMLStreamException e) {
            System.out.println("An error occurred during parsing: " + e.getMessage());
        }
        return false;
    }

    private static String getAttribute(StartElement startElement, String name) {
        Attribute attr = startElement.getAttributeByName(new javax.xml.namespace.QName(name));
        return attr != null ? attr.getValue() : "";
    }

    public static void outDuplicates(Duplicates duplicates) {
        for (String key : duplicates.getDuplicatesMap().keySet()) {
            if (duplicates.getDuplicatesMap().get(key) > 1) {
                System.out.println(key + " => Count: " + duplicates.getDuplicatesMap().get(key));
            }
        }
    }

    public static void outFloors(Floors floors) {
        for (String key : floors.getFloorMap().keySet()) {
            System.out.println("City: " + key);
            System.out.println("1 floor: " + floors.getFloorMap().get(key)[0]);
            System.out.println("2 floors: " + floors.getFloorMap().get(key)[1]);
            System.out.println("3 floors: " + floors.getFloorMap().get(key)[2]);
            System.out.println("4 floors: " + floors.getFloorMap().get(key)[3]);
            System.out.println("5 floors: " + floors.getFloorMap().get(key)[4]);
            System.out.println();
        }
    }
}