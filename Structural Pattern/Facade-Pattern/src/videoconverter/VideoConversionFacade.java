package videoconverter;

import java.io.File;

public class VideoConversionFacade {

	public File convertVideo(String fileName, String format) {
		System.out.println("VideoConversionFacade: Conversion started!!");
		
		VideoFile videoFile = new VideoFile(fileName);
		
		Codec sourceCodec = CodecFactory.extract(videoFile);
		VideoFile buffer = BitrateReader.read(videoFile, sourceCodec);
		Codec destinationCodec;
		
		if(format.equals("mp4")) {
			destinationCodec = new Mp4CompressionCodec();
		}else {
			destinationCodec = new OggCompressionCodec();
		}
				
		VideoFile convertedFile = BitrateReader.convert(buffer, destinationCodec);
		
		File finalFile = AudioMixer.fix(convertedFile);	
		System.out.println("VideoConversionFacade: Conversion completed!!");
		return finalFile;	
	}
}
