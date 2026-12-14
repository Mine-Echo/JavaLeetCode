package LeetCodeHot100.dynamic_programming;

import java.util.List;

public class LC139 {
    public boolean wordBreak(String s, List<String> wordDict) {
        int n = s.length();
        boolean[] can = new boolean[n + 1];
        can[0] = true;

        for (int i = 1; i <= n; i++) {
            for (String word : wordDict) {
                int len = word.length();
                if (len > i) continue;                  // 剪枝
                int index = i - len;
                if (!can[index]) continue;              // 前驱不可达，跳过
                if (s.startsWith(word, index)) {        // 零拷贝比较
                    can[i] = true;
                    break;
                }
            }
        }
        return can[n];
    }
}
