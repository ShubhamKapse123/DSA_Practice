package org.example;
//Bill Pugh approach
public class Singleton {
//safety from reflection
private Singleton(){
    if(Holder.instance!=null){
        throw new IllegalStateException("Use getInstance()");
    }
}

    private static class Holder{
    public static final Singleton instance= new Singleton();
    }

    public static Singleton getInstance(){
    return Holder.instance;
    }
}

//safety for reflection and serialization
enum EnumSingleton{
    INSTANCE
}