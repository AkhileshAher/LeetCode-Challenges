import java.util.ArrayList;
import java.util.List;

class Solution 
{
    public String getHappyString(int n, int k) 
    {
        List<String> h = new ArrayList<>();
        g(n, "", h);

        if (k > h.size()) 
        {
            return "";
        }

        return h.get(k - 1);
    }

    public void g(int n, String c, List<String> h) 
    {
        if (c.length() == n) 
        {
            h.add(c);
            return;
        }

        for (char ch : new char[]{'a', 'b', 'c'}) 
        {
            if (c.isEmpty() || c.charAt(c.length() - 1) != ch) 
            {
                g(n, c + ch, h);
            }
        }
    }
}
