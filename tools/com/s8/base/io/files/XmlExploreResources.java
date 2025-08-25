package com.s8.base.io.files;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import com.s8.base.io.files.mime.MimeType;
import com.s8.base.io.json.types.JSON_CompilingException;
import com.s8.base.io.xml.codebase.XML_Codebase;

public class XmlExploreResources {

	
	/**
	 * 
	 * @param args
	 * @throws Exception 
	 * @throws JSON_CompilingException
	 */
	public static void main(String[] args) throws Exception {

		String localRootPathname = "/Users/pc/qx/git/S8-bohr-io-neon/web-sources/S8-core-bohr-neon";
		String webRootPathname = "/S8-core-bohr-neon";
		
		S8ResourcesScanner scanner = new S8ResourcesScanner(localRootPathname, true);
		
		List<S8Resource> list = new ArrayList<>();
		scanner.scan(Set.of(MimeType.CSS, MimeType.JS, MimeType.HTML), list);
		
		S8WebResources resources = new S8WebResources();
		resources.rootPathname = webRootPathname;
		resources.resources = list;
		
		XML_Codebase codebase = XML_Codebase.from(S8WebResources.class);
		codebase.serialize(resources, new File("/Users/pc/qx/git/S8-bohr-io-neon/web-sources/resources.xml"));
		
	}

}
