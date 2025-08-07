package com.s8.base.io.files;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.FileVisitor;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;
import java.util.Set;

import com.s8.base.io.files.mime.MimeParser;
import com.s8.base.io.files.mime.MimeType;

public class S8BuildResourcesScanner {

	public final Path rootPath;
	
	
	public final boolean isVerbose;
	
	public S8BuildResourcesScanner(String localRootPathname, boolean isVerbose) {
		super();
		this.rootPath = Path.of(localRootPathname);
		this.isVerbose = isVerbose;
	}
	
	public void scan(Set<MimeType> filteredTypes, List<S8WebResource> resources) throws IOException {
		
		Files.walkFileTree(rootPath, new FileVisitor<Path>() {

			@Override
			public FileVisitResult preVisitDirectory(Path path, BasicFileAttributes attributes) throws IOException {
				//ctx.getUpdater().register(path);
				return FileVisitResult.CONTINUE;
			}

			@Override
			public FileVisitResult visitFile(Path path, BasicFileAttributes attributes) throws IOException {
				
				if(attributes.isRegularFile()){
					
					String webPathname = rootPath.relativize(path).toString();
					MimeType fileType = MimeParser.parseFilename(webPathname);
					if(fileType != null && filteredTypes.contains(fileType)) {
						S8WebResource resource = new S8WebResource();
						resource.path = webPathname;
						resource.size = attributes.size();
						resource.type = fileType;
						resources.add(resource);
					}
					
				}
				return FileVisitResult.CONTINUE;
			}

			@Override
			public FileVisitResult visitFileFailed(Path path, IOException exception) throws IOException {
				if(isVerbose) {
					System.out.println("Failed to load file: "+path);
				}
				return FileVisitResult.CONTINUE;
			}

			@Override
			public FileVisitResult postVisitDirectory(Path dir, IOException exception) throws IOException {
				return FileVisitResult.CONTINUE;
			}
		});

		/* </filters> */
	}
	
	
}
