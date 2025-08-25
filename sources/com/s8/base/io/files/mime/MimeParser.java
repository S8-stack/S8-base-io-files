package com.s8.base.io.files.mime;


/**
 * 
 */
public class MimeParser {


	/**
	 * 
	 * @param filename
	 * @return the MIME type if successfully parsed null otherwise
	 */
	public static MimeType parseFilename(String filename) {
		
		String fileExtension = filename.substring(filename.lastIndexOf('.'));

		switch(fileExtension){
		
		case ".glsh" : 
		case ".dat" : 
				return MimeType.OCTET_STREAM;
		
		case ".js" : return MimeType.JS;
		
		case ".json" : return MimeType.JSON;
		
		case ".xml" : return MimeType.XML;
		
		case ".zip" : return MimeType.ZIP;

		case ".svg" : return MimeType.SVG;
		
		case ".mpeg" : return MimeType.MPEG;
		
		case ".mp4" : return MimeType.MP4;
		
		case ".css" : return MimeType.CSS;
		
		case ".html" : return MimeType.HTML;
		
		case ".csv" : return MimeType.CSV;
		
		case ".png" : return MimeType.PNG;
		
		case ".gif" : return MimeType.GIF;
		
		case ".jpg" : 
		case ".jpeg" : return MimeType.JPEG;
		
		case ".txt" : return MimeType.TEXT;
		
		default : return null;
		}
	}
}
