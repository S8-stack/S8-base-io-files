/**
 * 
 */

import com.s8.api.meta.S8ModuleDescriptor;
import com.s8.base.io.files.S8BaseIoFiles;

/**
 * 
 */
@S8ModuleDescriptor(def = S8BaseIoFiles.class)
open module com.s8.base.io.files {
	

	exports com.s8.base.io.files;
	exports com.s8.base.io.files.mime;
	
	requires transitive com.s8.api;
	
	requires transitive com.s8.base.io.json;
	requires transitive com.s8.base.io.xml;
	
	
}