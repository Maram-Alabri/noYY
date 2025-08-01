public class noYY {
    public List<String> noYY(List<String> strings) {
        List<String> result = new ArrayList<>();

        for (String str : strings) {
            String withY = str + "y";
            if (!withY.contains("yy")) {
                result.add(withY);
            }
        }

        return result;
    }

}
