package videoconverter;

public class CodecFactory {

	public static Codec extract(VideoFile file) {
		
		String type = file.getCodecType();
		if(type.equals("mp4")){
			System.out.println("CodecFactory: Extracting mp4 audio...");
			return new Mp4CompressionCodec();
		}else {
			System.out.println("CodecFactory: Extracting ogg audio...");
			return new OggCompressionCodec();	
			}		
	}
}
