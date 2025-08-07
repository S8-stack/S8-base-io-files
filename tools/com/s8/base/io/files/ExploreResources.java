package com.s8.base.io.files;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import com.s8.base.io.files.mime.MimeType;
import com.s8.base.io.json.Json;
import com.s8.base.io.json.types.JSON_CompilingException;

public class ExploreResources {

	
	/**
	 * 
	 * @param args
	 * @throws IOException
	 * @throws JSON_CompilingException
	 */
	public static void main(String[] args) throws IOException, JSON_CompilingException {

		String localRootPathname = "/Users/pc/qx/git/S8-bohr-io-neon/web-sources/S8-core-bohr-neon";
		String webRootPathname = "/S8-core-bohr-neon";
		
		S8BuildResourcesScanner scanner = new S8BuildResourcesScanner(localRootPathname, webRootPathname, true);
		
		List<S8WebResource> list = new ArrayList<>();
		scanner.scan(Set.of(MimeType.CSS, MimeType.JS, MimeType.HTML), list);
		
		S8WebResources resources = new S8WebResources();
		resources.resources = list;
		
		Json.write(resources, "/Users/pc/qx/git/S8-bohr-io-neon/web-sources/resources.js");
		
	}

}
