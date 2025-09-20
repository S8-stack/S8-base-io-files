package com.s8.base.io.files.mime;

import static com.s8.base.io.files.mime.MimeTopType.APPLICATION;
import static com.s8.base.io.files.mime.MimeTopType.AUDIO;
import static com.s8.base.io.files.mime.MimeTopType.IMAGE;
import static com.s8.base.io.files.mime.MimeTopType.VIDEO;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;




/**
 * </p>
 * 
 * </p>
 * @author pc
 *
 */
public enum MimeType {
		
	/**
	 * application/octet-stream for sending byte chain to the client
	 */
	OCTET_STREAM(APPLICATION, "octet-stream", new String[]{ ".glsh", ".dat"}),
	
	JS(APPLICATION, "javascript", ".js"),
	
	JSON(APPLICATION, "json", ".json"),
	
	
	/**
	 * 
	 */
	XML(APPLICATION, "xml", ".xml"),

	
	/**
	 * 
	 */
	ZIP(APPLICATION, "zip", ".zip"),

	
	/**
	 * 
	 */
	SVG(IMAGE, "svg+xml", ".svg"),
	
	MPEG(AUDIO, "mpeg", ".mpeg"),
	
	MP4(VIDEO, "mp4", ".mp4"),
	
	
	PNG(IMAGE, "png", ".png"),
	
	GIF(IMAGE, "gif", ".gif"),
	
	JPEG(IMAGE, "jpeg", ".jpeg"), 
	

	CSS(MimeTopType.TEXT, "css", ".css"),
	
	HTML(MimeTopType.TEXT, "html", ".html"),
	
	
	/**
	 * There is an RFC which covers it and says to use text/csv.

	This RFC updates RFC 4180.
	 */
	CSV(MimeTopType.TEXT, "csv", ".csv"),
	
	TEXT(MimeTopType.TEXT, "plain", ".jpeg", ".jpg"),
	
	JAVA(MimeTopType.TEXT, "x-java-source", ".java");
	
	
	
	public MimeTopType topType;
	
	public String template;
	
	public String[] extensions;
	
	
	private MimeType(MimeTopType topType, String template, String... extensions) {
		this.topType = topType;
		this.template = topType.template + '/' + template;
		this.extensions = extensions;
	}
	
	
	@Override
	public String toString() {
		return name();
	}
	
	
	private static boolean isInitialized = false;

	private static Map<String, MimeType> MAP;
	
	private static Map<String, MimeType> EXTENSIONS;
	
	

	
	private static void initialize() {
		if(!isInitialized) {
			
			MAP = new HashMap<>();
			
			EXTENSIONS = new HashMap<>();
			
			try (InputStream inputStream = MimeType.class.getResourceAsStream("types.xml")){
				for(MimeType type : values()) {
					MAP.put(type.template, type);
					if(type.extensions!=null) {
						for(String ext : type.extensions) {
							EXTENSIONS.put(ext, type);		
						}
					}
				}
			} 
			catch (IOException e) {
				System.err.println("Failed to read MIME types due to: "+e.getMessage());
				e.printStackTrace();
			}
			
			isInitialized = true;
		}
	}
	
	/**
	 * 
	 * @param value
	 * @return
	 */
	public static MimeType get(String template){
		initialize();
		return MAP.get(template);
	}
	
	
	public final static Pattern FILENAME_PATTERN = Pattern.compile("[\\w\\./-]*(\\.\\w+)");

	
	public static MimeType find(String filname) {
		initialize();
		Matcher matcher = FILENAME_PATTERN.matcher(filname);
		if(!matcher.matches()) {
			return null;
		}
		String extension = matcher.group(1);
		return EXTENSIONS.get(extension);
	}
	
	
	public static MimeType parseFilename(String filename) throws IOException {
		return MimeParser.parseFilename(filename);
	}
	
	
	
	/**
	 * 
	 * @param pathname
	 * @return
	 * @throws IOException 
	 */
	public String[] getPathnameVariants(String pathname) throws IOException {
		if(extensions.length < 2) {
			return new String[] { pathname };
		}
		else {
			int index = pathname.lastIndexOf('.');
			if(index < 0) { throw new IOException("No extension for the pathname"); }
			String mainName = pathname.substring(0, index);
			int n = extensions.length;
			String[] variants = new String[n];
			for(int i = 0; i<n; i++) {
				variants[i] = mainName.concat(extensions[i]);
			}
			return variants;
		}
	}
	

}
