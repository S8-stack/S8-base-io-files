package com.s8.base.io.files;

import java.io.IOException;

import com.s8.base.io.json.types.JSON_CompilingException;

public class ExploreResources {

	
	/**
	 * 
	 * @param args
	 * @throws IOException
	 * @throws JSON_CompilingException
	 */
	public static void main(String[] args) throws IOException, JSON_CompilingException {

		/*
		String localRootPathname = "/Users/pc/qx/git/S8-bohr-io-neon/web-sources/S8-core-bohr-neon";
		String webRootPathname = "/S8-core-bohr-neon";
		
		S8ResourcesScanner scanner = new S8ResourcesScanner(localRootPathname, webRootPathname, true);
		
		List<S8Resource> list = new ArrayList<>();
		scanner.scan(Set.of(MimeType.CSS, MimeType.JS, MimeType.HTML), list);
		
		S8WebResources resources = new S8WebResources();
		resources.resources = list;
		
		Json.write(resources, "/Users/pc/qx/git/S8-bohr-io-neon/web-sources/resources.js");
		*/
	}

}
