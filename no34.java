public class no34 {
    public List<String> no34(List<String> strings) {
        List<String> result = new ArrayList<>();

        for (String str : strings) {
            int len = str.length();
            if (len != 3 && len != 4) {
                result.add(str);
            }
        }

        return result;
    }

}
