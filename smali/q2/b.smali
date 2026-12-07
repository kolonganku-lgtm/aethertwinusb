###### Class q2.b (q2.b)
.class public final Lq2/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lq2/a;


# direct methods
.method public static constructor <clinit>()V
    .registers 11

    .line 1
    const-class v0, Lq2/a;

    const-string v1, "java.specification.version"

    .line 2
    invoke-static {v1}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const v2, 0x10006

    if-eqz v1, :cond_48

    const/4 v3, 0x6

    const/16 v4, 0x2e

    const/4 v5, 0x0

    .line 3
    invoke-static {v1, v4, v5, v5, v3}, Lx2/d;->w(Ljava/lang/CharSequence;CIZI)I

    move-result v3

    const/high16 v6, 0x10000

    if-gez v3, :cond_20

    .line 4
    :try_start_19
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v1
    :try_end_1d
    .catch Ljava/lang/NumberFormatException; {:try_start_19 .. :try_end_1d} :catch_48

    mul-int v2, v1, v6

    goto :goto_48

    :cond_20
    add-int/lit8 v7, v3, 0x1

    const/4 v8, 0x4

    .line 5
    invoke-static {v1, v4, v7, v5, v8}, Lx2/d;->w(Ljava/lang/CharSequence;CIZI)I

    move-result v4

    if-gez v4, :cond_2d

    .line 6
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v4

    .line 7
    :cond_2d
    invoke-virtual {v1, v5, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v3

    const-string v5, "(this as java.lang.Strin\u2026ing(startIndex, endIndex)"

    invoke-static {v3, v5}, Lg2/e;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    invoke-virtual {v1, v7, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v5}, Lg2/e;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    :try_start_3d
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v3

    mul-int/2addr v3, v6

    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v1
    :try_end_46
    .catch Ljava/lang/NumberFormatException; {:try_start_3d .. :try_end_46} :catch_48

    add-int v2, v3, v1

    :catch_48
    :cond_48
    :goto_48
    const v1, 0x10008

    const-string v3, "ClassCastException(\"Inst\u2026baseTypeCL\").initCause(e)"

    const-string v4, ", base type classloader: "

    const-string v5, "Instance classloader: "

    const-string v6, "Class.forName(\"kotlin.in\u2026entations\").newInstance()"

    if-lt v2, v1, :cond_d5

    :try_start_55
    const-string v1, "kotlin.internal.jdk8.JDK8PlatformImplementations"

    .line 10
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1, v6}, Lg2/e;->c(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_62
    .catch Ljava/lang/ClassNotFoundException; {:try_start_55 .. :try_end_62} :catch_95

    :try_start_62
    check-cast v1, Lq2/a;
    :try_end_64
    .catch Ljava/lang/ClassCastException; {:try_start_62 .. :try_end_64} :catch_66
    .catch Ljava/lang/ClassNotFoundException; {:try_start_62 .. :try_end_64} :catch_95

    goto/16 :goto_15d

    :catch_66
    move-exception v7

    :try_start_67
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v8

    new-instance v9, Ljava/lang/ClassCastException;

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v9, v1}, Ljava/lang/ClassCastException;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9, v7}, Ljava/lang/ClassCastException;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    move-result-object v1

    invoke-static {v1, v3}, Lg2/e;->c(Ljava/lang/Object;Ljava/lang/String;)V

    throw v1
    :try_end_95
    .catch Ljava/lang/ClassNotFoundException; {:try_start_67 .. :try_end_95} :catch_95

    :catch_95
    :try_start_95
    const-string v1, "kotlin.internal.JRE8PlatformImplementations"

    .line 11
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1, v6}, Lg2/e;->c(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_a2
    .catch Ljava/lang/ClassNotFoundException; {:try_start_95 .. :try_end_a2} :catch_d5

    :try_start_a2
    check-cast v1, Lq2/a;
    :try_end_a4
    .catch Ljava/lang/ClassCastException; {:try_start_a2 .. :try_end_a4} :catch_a6
    .catch Ljava/lang/ClassNotFoundException; {:try_start_a2 .. :try_end_a4} :catch_d5

    goto/16 :goto_15d

    :catch_a6
    move-exception v7

    :try_start_a7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v8

    new-instance v9, Ljava/lang/ClassCastException;

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v9, v1}, Ljava/lang/ClassCastException;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9, v7}, Ljava/lang/ClassCastException;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    move-result-object v1

    invoke-static {v1, v3}, Lg2/e;->c(Ljava/lang/Object;Ljava/lang/String;)V

    throw v1
    :try_end_d5
    .catch Ljava/lang/ClassNotFoundException; {:try_start_a7 .. :try_end_d5} :catch_d5

    :catch_d5
    :cond_d5
    const v1, 0x10007

    if-lt v2, v1, :cond_158

    :try_start_da
    const-string v1, "kotlin.internal.jdk7.JDK7PlatformImplementations"

    .line 12
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1, v6}, Lg2/e;->c(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_e7
    .catch Ljava/lang/ClassNotFoundException; {:try_start_da .. :try_end_e7} :catch_119

    :try_start_e7
    check-cast v1, Lq2/a;
    :try_end_e9
    .catch Ljava/lang/ClassCastException; {:try_start_e7 .. :try_end_e9} :catch_ea
    .catch Ljava/lang/ClassNotFoundException; {:try_start_e7 .. :try_end_e9} :catch_119

    goto :goto_15d

    :catch_ea
    move-exception v2

    :try_start_eb
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v7

    new-instance v8, Ljava/lang/ClassCastException;

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v8, v1}, Ljava/lang/ClassCastException;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v2}, Ljava/lang/ClassCastException;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    move-result-object v1

    invoke-static {v1, v3}, Lg2/e;->c(Ljava/lang/Object;Ljava/lang/String;)V

    throw v1
    :try_end_119
    .catch Ljava/lang/ClassNotFoundException; {:try_start_eb .. :try_end_119} :catch_119

    :catch_119
    :try_start_119
    const-string v1, "kotlin.internal.JRE7PlatformImplementations"

    .line 13
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1, v6}, Lg2/e;->c(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_126
    .catch Ljava/lang/ClassNotFoundException; {:try_start_119 .. :try_end_126} :catch_158

    :try_start_126
    check-cast v1, Lq2/a;
    :try_end_128
    .catch Ljava/lang/ClassCastException; {:try_start_126 .. :try_end_128} :catch_129
    .catch Ljava/lang/ClassNotFoundException; {:try_start_126 .. :try_end_128} :catch_158

    goto :goto_15d

    :catch_129
    move-exception v2

    :try_start_12a
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    new-instance v6, Ljava/lang/ClassCastException;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v6, v0}, Ljava/lang/ClassCastException;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v2}, Ljava/lang/ClassCastException;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    move-result-object v0

    invoke-static {v0, v3}, Lg2/e;->c(Ljava/lang/Object;Ljava/lang/String;)V

    throw v0
    :try_end_158
    .catch Ljava/lang/ClassNotFoundException; {:try_start_12a .. :try_end_158} :catch_158

    .line 14
    :catch_158
    :cond_158
    new-instance v1, Lq2/a;

    invoke-direct {v1}, Lq2/a;-><init>()V

    .line 15
    :goto_15d
    sput-object v1, Lq2/b;->a:Lq2/a;

    return-void
.end method
