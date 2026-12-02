/*
 * @author: YuZhangWang
 * @date: 2026-12-03 03:31:49
 * @link: https://yuzhang.wang/
 */

package main;

import java.util.*;

public class MyStack<T>
{
    ArrayList Elements = new ArrayList<>();

    public boolean isEmpty()
    {
        return Elements.isEmpty();
    }

    public T Peek()
    {
        return (T)Elements.get(0);
    }

    public T Pop()
    {
        return (T)Elements.remove(0);
    }

    public void Push(T Element)
    {
        Elements.add(0, Element);
    }

    public int size()
    {
        return Elements.size();
    }

    public void clear()
    {
        Elements.clear();
    }
}
