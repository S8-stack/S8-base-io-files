package com.s8.base.io.files;

import com.s8.api.S8;
import com.s8.api.meta.S8Module;

/**
 * 
 */
public class S8BaseIoFiles {

	public final static S8Module MODULE = S8.MODULE_FACTORY.create("S8/S8-base-io-files", S8BaseIoFiles.class, _ -> {
		//params.setWebSources("S8-core-io-bytes");
	});
}
