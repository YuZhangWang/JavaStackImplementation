/*
 * @author: YuZhangWang
 * @date: 2026-12-03 03:31:50
 * @link: https://yuzhang.wang/
 */

package main;

public class MyStackTest
{
    public static void main(String[] args)
    {
        MyStack<String> Stack = new MyStack<>();
        System.out.println("是否为空:" + Stack.isEmpty());
        Stack.Push("1");
        Stack.Push("2");
        System.out.println("是否为空:" + Stack.isEmpty());
        System.out.println(Stack.Pop());
        System.out.println(Stack.Peek());
        System.out.println("当前元素个数:" + Stack.size());
        Stack.clear();
        System.out.println("清空后 当前元素个数:" + Stack.size());
    }
}
