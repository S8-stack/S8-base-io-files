/**
 * 
 */

import com.s8.meta.modular.S8Module;

@S8Module(target = "S8-base-io-files")
open module com.s8.base.io.files {
	

	exports com.s8.base.io.files;
	exports com.s8.base.io.files.mime;
	
	requires transitive com.s8.base.io.json;
	requires transitive com.s8.base.io.xml;
	requires transitive com.s8.meta;
	
}