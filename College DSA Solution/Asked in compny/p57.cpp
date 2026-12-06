using System;
using System.Collections.Generic;

class MyStore
{
    private Dictionary<string, string> data =
        new Dictionary<string, string>();

    public string this[string key]
    {
        get
        {
            if (data.ContainsKey(key))
            {
                return data[key];
            }

            return "Key Not Found";
        }

        set
        {
            data[key] = value;
        }
    }
}

class Program
{
    static void Main()
    {
        MyStore store = new MyStore();

        store["Language"] = "C#";
        store["Database"] = "SQL Server";

        Console.WriteLine(store["Language"]);
        Console.WriteLine(store["Database"]);
        Console.WriteLine(store["Python"]);
    }
}