/**
 * 
 */

import com.s8.base.io.files.S8BaseIoFiles;
import com.s8.meta.env.modular.S8ModuleDescriptor;

/**
 * 
 */
@S8ModuleDescriptor(def = S8BaseIoFiles.class)
open module com.s8.base.io.files {
	

	exports com.s8.base.io.files;
	exports com.s8.base.io.files.mime;
	
	requires transitive com.s8.base.io.json;
	requires transitive com.s8.base.io.xml;
	requires transitive com.s8.meta.env;
	
}