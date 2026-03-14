package rotha.istad.pipeline.stream;



public class DataXmlDeserializer extends XmlStringDeserializer<RecordData>{
    public DataXmlDeserializer() {
        super(RecordData.class);
    }
}

