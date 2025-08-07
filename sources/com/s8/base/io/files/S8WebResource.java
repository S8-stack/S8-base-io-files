package com.s8.base.io.files;

import com.s8.base.io.files.mime.MimeType;
import com.s8.base.io.json.JSON_Field;
import com.s8.base.io.json.JSON_Type;
import com.s8.base.io.xml.annotations.XML_GetAttribute;
import com.s8.base.io.xml.annotations.XML_GetValue;
import com.s8.base.io.xml.annotations.XML_SetAttribute;
import com.s8.base.io.xml.annotations.XML_SetValue;
import com.s8.base.io.xml.annotations.XML_Type;

@JSON_Type(name = "S8WebResource")
@XML_Type(name = "file")
public class S8WebResource {


	@JSON_Field(name = "type")
	public MimeType type;

	@JSON_Field(name = "size")
	public long size;

	@JSON_Field(name = "path")
	public String path;
	
	
	@XML_GetValue
	public String getPath() {
		return path;
	}

	@XML_SetValue
	public void setPath(String path) {
		this.path = path;
	}

	@XML_GetAttribute(name = "size")
	public long getSize() {
		return size;
	}

	@XML_SetAttribute(name = "path")
	public void setSize(long size) {
		this.size = size;
	}

	@XML_GetAttribute(name = "type")
	public MimeType getType() {
		return type;
	}
	
	@XML_SetAttribute(name = "type")
	public void setType(MimeType type) {
		this.type = type;
	}
	
	
	
}
