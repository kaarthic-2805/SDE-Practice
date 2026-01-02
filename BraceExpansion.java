import java.util.*;

class BraceExpansionII {

    public List<String> braceExpansionII(String s) {
        Stack<Set<String>> concatStack = new Stack<>();
        Stack<Set<String>> unionStack = new Stack<>();

        Set<String> curr = new HashSet<>();
        curr.add("");

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == '{') {
                concatStack.push(curr);
                unionStack.push(new HashSet<>());
                curr = new HashSet<>();
                curr.add("");
            }
            else if (ch == ',') {
                unionStack.push(union(unionStack.pop(), curr));
                curr = new HashSet<>();
                curr.add("");
            }
            else if (ch == '}') {
                Set<String> unionRes = union(unionStack.pop(), curr);
                Set<String> prev = concatStack.pop();   // ✅ FIX
                curr = concat(prev, unionRes);
            }
            else {
                curr = appendChar(curr, ch);
            }
        }

        List<String> ans = new ArrayList<>(curr);
        Collections.sort(ans);
        return ans;
    }

    private Set<String> union(Set<String> a, Set<String> b) {
        Set<String> res = new HashSet<>(a);
        res.addAll(b);
        return res;
    }

    private Set<String> concat(Set<String> a, Set<String> b) {
        Set<String> res = new HashSet<>();
        for (String i : a)
            for (String j : b)
                res.add(i + j);
        return res;
    }

    private Set<String> appendChar(Set<String> set, char ch) {
        Set<String> res = new HashSet<>();
        for (String s : set)
            res.add(s + ch);
        return res;
    }

    public static void main(String[] args) {
        BraceExpansionII obj = new BraceExpansionII();
        Scanner sc = new Scanner(System.in);
        String expression = sc.next();
        System.out.println(obj.braceExpansionII(expression));
        sc.close();
    }
}