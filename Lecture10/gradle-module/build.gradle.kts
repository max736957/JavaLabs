plugins { `java-library` }
java { toolchain { languageVersion.set(JavaLanguageVersion.of(21)) } }
sourceSets { main { java { setSrcDirs(listOf("src/com.university.modlib/java")) } } }
