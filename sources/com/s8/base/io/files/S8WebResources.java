package com.s8.base.io.files;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import com.s8.base.io.json.JSON_Field;
import com.s8.base.io.json.JSON_Type;
import com.s8.base.io.xml.annotations.XML_GetElement;
import com.s8.base.io.xml.annotations.XML_SetElement;
import com.s8.base.io.xml.annotations.XML_Type;

@JSON_Type(name = "S8WebResources")
@XML_Type(name = "S8WebResources", root = true)
public class S8WebResources {

	@JSON_Field(name = "root")
	public String rootPathname;
	
	@JSON_Field(name = "resources")
	public List<S8WebResource> resources = new ArrayList<>();
	
	
	/**
	 * 
	 * @param assetBuilder
	 */
	@XML_SetElement(name = "root")
	public void setRootPathname(String pathname) {
		this.rootPathname = pathname;
	}
	
	/**
	 * 
	 * @param assetBuilder
	 */
	@XML_GetElement(name = "root")
	public String getRootPathname() {
		return rootPathname;
	}


	
	/**
	 * 
	 * @param assetBuilder
	 */
	@XML_SetElement(name = "rsrc")
	public void appendResource(S8WebResource resource) {
		this.resources.add(resource);
	}


	/**
	 * 
	 * @param assetBuilder
	 */
	@XML_GetElement(name = "rsrc")
	public void getResources(Consumer<S8WebResource> consumer) {
		if(resources != null) { resources.forEach(consumer); }
	}
	
}
