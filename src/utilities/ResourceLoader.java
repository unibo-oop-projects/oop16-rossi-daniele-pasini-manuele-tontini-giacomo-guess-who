package utilities;


/***/
public final class ResourceLoader {

    private ResourceLoader() {

    }

    /** 
     * @param path .
     * @return .
     */
    public static String load(final String path) {
        return ResourceLoader.class.getResource(path).getPath();
    }
}
