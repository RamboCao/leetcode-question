电话号码组合
是一种组合问题
是通过 startIndex 解决的问题
枚举在 Core 函数中解决
遍历每一个字符
添加该字符
临时的链中添加该字符
然后删除该字符

通过 startIndex 自然枚举到 digits 的下一位
在 for 循环里边遍历每一个字符

重要的代码
```java
class Solution {
    private List<String> res = new ArrayList<>();
    String[] rel = new String[]{"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

    public List<String> letterCombinations(String digits) {
        if (digits.isBlank()){
            return res;
        }
        letterCombinationsCore(digits, 0, new StringBuilder());
        return res;
    }

    private void letterCombinationsCore(String digits, int index, StringBuilder temp) {
        if (temp.length() == digits.length()){
            res.add(temp.toString());
            return;
        }
        String number2Char = rel[digits.charAt(index) - '0'];
        for (Character c : number2Char.toCharArray()){
            temp.append(c.toString());
            letterCombinationsCore(digits, index + 1, temp);
            temp.deleteCharAt(temp.length() - 1);
        }
    }
}


```