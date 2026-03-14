package rotha.istad.pipeline.stream;


import org.apache.avro.generic.GenericRecord;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.w3c.dom.Document;
import org.xml.sax.InputSource;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.StringReader;
import java.util.function.Consumer;
import java.util.function.Function;

@Configuration
public class StreamConfig {

    // Supplier for producing message into kafka topic
    // Function for processing message and send to destination kafka topic
    // Consumer for consuming message from kafka topic

    @Bean
    public Consumer<Product> processProduct() {
        return product -> {
            System.out.println("obj product: " + product.getCode());
            System.out.println("obj product: " + product.getQty());
        };
    }

    @Bean
    public Function<Product, Product> processProductDetail() {
        return product -> {
            System.out.println("obj product: " + product.getCode());
            System.out.println("obj product: " + product.getQty());
//            processing
            product.setCode("ISTAD: "+product.getCode());
//            producing
            return product;
        };

    }

//    @Bean
//    public Function<GenericRecord, Product> processDebeziumProduct() {
//        return record -> {
//            GenericRecord after = (GenericRecord) record.get("after");
//            if (after != null) {
//                String code = after.get("code") != null ? after.get("code").toString() : "N/A";
//                Integer qty = after.get("qty") != null ? (Integer) after.get("qty") : 0;
//
//                System.out.println("Debezium -> Product Code: " + code);
//                System.out.println("Debezium -> Product Qty: " + qty);
//
//
//                Product product = new Product();
//                product.setCode(code);
//                product.setQty(qty);
//
//                return product;
//            }
//            return null;
//        };
//    }


    @Bean
    public Function<GenericRecord, RecordData> processDebeziumRecordXml() {
        return record -> {
            GenericRecord after = (GenericRecord) record.get("after");
            if (after != null) {
                String recid = after.get("RECID") != null ? after.get("RECID").toString() : "N/A";
                String xmldata = after.get("XMLDATA") != null ? after.get("XMLDATA").toString() : null;

                if (xmldata != null) {
                    try {
                        // Parse XML to extract name and role
                        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
                        DocumentBuilder builder = factory.newDocumentBuilder();
                        Document doc = builder.parse(new InputSource(new StringReader(xmldata)));

                        String name = doc.getElementsByTagName("name").item(0).getTextContent();
                        String role = doc.getElementsByTagName("role").item(0).getTextContent();

                        RecordData recordXml = new RecordData();
                        recordXml.setRecid(recid);
                        recordXml.setName(name);
                        recordXml.setRole(role);

                        System.out.println("Record ID: " + recid);
                        System.out.println("Name: " + name);
                        System.out.println("Role: " + role);

                        return recordXml;
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
            return null;
        };
    }


    // A simple processor: Takes a string, makes it uppercase, and sends it on
    @Bean
    public Consumer<String> processMessage() {
        return input -> {
            System.out.println("Processing: " + input);
        };
    }


}
