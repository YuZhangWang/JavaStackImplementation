# Stack Implementation · JavaStackImplementation

![Language](https://img.shields.io/badge/Language-Java-2563eb)
![Archive](https://img.shields.io/badge/Archive-Coursework-0f766e)
![Status](https://img.shields.io/badge/Status-Verified-16a34a)

> Stack Implementation记录了 YuZhangWang 在 Java学习笔记 中的一次真实编程实践，当前版本围绕线性数据结构补全了构建、运行、边界和来源说明。

## 项目简介

这是 YuZhangWang 在**没有使用生成式 AI 辅助写代码的年代**完成并保存下来的独立课程项目。原始代码记录了课程训练中的问题拆解、数据结构和程序设计过程；当前仓库在此基础上完成了可读性整理、构建入口补全、敏感信息清理和运行文档补齐。

项目所在学习分类为 **Java学习笔记**。本仓库只发布当前目录中能够确认属于个人作业的源码，不包含第三方 clone、聚合仓库缓存、IDE 构建产物或数据库运行目录。

## 项目亮点

- 保留原始问题意图，同时以当前的工程标准补充入口、依赖和验证说明。
- 代码规模为 **2 个源码/配置文件、约 47 行有效代码**，适合直接阅读和二次练习。
- 核心主题是 **线性数据结构**，涉及 顺序表、链表、栈或队列 中的 头指针、尾指针、容量、长度、节点连接和删除后的资源释放。
- 个人作者水印已覆盖 **2 个文本文件**；新增的 README、构建文件和忽略规则不计入原始水印统计。
- 已加入可独立使用的 `.gitignore` 和构建说明，避免把本地 IDE、缓存、资源和二进制产物一起提交。

## 技术栈

| 项目项 | 内容 |
| --- | --- |
| 分类 | Java学习笔记 |
| 主要语言 | Java |
| 源码规模 | 47 行 |
| 原始目录 | `Java/14StackImplementation` |
| 早期聚合仓库 | [`Java-Demo`](https://github.com/YuZhangWang/Java-Demo) |
| 独立仓库 | [`JavaStackImplementation`](https://github.com/YuZhangWang/JavaStackImplementation) |
| 配套博客 | [Stack Implementation](https://yuzhang.wang/project-java-stack-implementation/) |

## 目录结构

```text
.gitignore
src/
  main/
    MyStack.java
    MyStackTest.java
```

主要入口：

- 请查看项目目录

## 快速开始

```powershell
# 先确认当前目录下的源码包结构
Get-ChildItem -Recurse -Filter *.java
javac -encoding UTF-8 <源文件列表>
java <包含 main 方法的类名>
```

## 核心设计

该项目的关键不变量是：**链表修改必须保证断链前后节点仍可达，顺序表必须保证长度不越过容量**。

从源码中可以观察到以下结构：

- 函数与流程：`isEmpty`、`Peek`、`Pop`、`Push`、`size`、`clear`、`main`
- 类与数据模型：`MyStack`、`MyStackTest`
- 主要复杂度判断：按位置访问在数组中是常数时间，在链表中通常需要线性扫描；结构修改则取决于是否已经持有目标节点
- 需要重点验证的边界：空结构、首尾插入删除、重复元素、容量边界和连续操作后的结构一致性

## 核心代码片段

以下片段来自仓库中的真实实现，仅用于快速理解控制流：

```java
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
```

## 正确性与边界

阅读或修改本项目时，建议至少检查以下事项：

| 检查项 | 关注点 |
| --- | --- |
| 正常路径 | 输入满足题目前提时，结果是否与手工计算一致 |
| 空输入 | 空集合、空字符串或没有可处理记录时，是否安全退出 |
| 边界值 | 最小/最大值、重复值和临界资源是否被正确处理 |
| 失败路径 | 非法输入或资源不可用时，是否释放资源并给出明确结果 |
| 历史兼容 | 重构前后的行为和命名是否保持可解释的对应关系 |

由于这是课程项目，函数边界和输入格式仍带有当时的练习语境。README 不把“能够运行”夸大为“可以用于生产”；真实工程还需要更完整的测试、日志、配置管理和安全审查。

## 与线上旧版本的关系

本仓库与早期聚合仓库 `Java-Demo` 中保存的课程代码同源。当前版本重新整理了目录、命名、注释与工程说明，因此没有把旧目录直接复制成新仓库。

当前版本更强调以下差异：

1. 数字前缀和旧式缩写已改成可读的项目与类名；
2. 统一了左大括号换行、作者水印和个人工程约定；
3. 清除了 `.idea`、构建缓存、第三方依赖目录和可能包含凭据的本地配置；
4. 将分散的课程代码按独立项目拆分，使每个仓库都能单独描述和验证。

## 可继续改进

- 增加不变量检查函数，并在每次批量操作后打印结构快照。
- 为基础题目补充固定输入输出测试，为交互程序补充状态转换测试。
- 将输入解析、核心算法和展示层继续解耦。
- 增加一份最小样例数据，并说明如何复现文章中的结果。

## 相关文章

- 博客文章：[Stack Implementation](https://yuzhang.wang/project-java-stack-implementation/)
- GitHub 仓库：[JavaStackImplementation](https://github.com/YuZhangWang/JavaStackImplementation)
- 项目总览：[YuZhangWang 的项目档案](https://yuzhang.wang/project/)

## 作者

**YuZhangWang**

- 博客：<https://yuzhang.wang/>
- GitHub：<https://github.com/YuZhangWang>

## 使用说明

本项目用于个人学习经历展示与课程知识复盘。仓库中的第三方名称、标准库接口和外部服务仍归各自权利人所有；除非另有说明，本项目不包含第三方项目的完整源码。未经作者书面许可，不应把本项目描述为生产级系统或商业交付。
