###### Class s2.c (s2.c)
.class public Ls2/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ls2/d;

.field public static final b:[Lv2/a;


# direct methods
.method public static constructor <clinit>()V
    .registers 2

    const/4 v0, 0x0

    :try_start_1
    const-string v1, "kotlin.reflect.jvm.internal.ReflectionFactoryImpl"

    .line 1
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    .line 2
    invoke-virtual {v1}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ls2/d;
    :try_end_d
    .catch Ljava/lang/ClassCastException; {:try_start_1 .. :try_end_d} :catch_e
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_d} :catch_e
    .catch Ljava/lang/InstantiationException; {:try_start_1 .. :try_end_d} :catch_e
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_d} :catch_e

    move-object v0, v1

    :catch_e
    if-eqz v0, :cond_11

    goto :goto_16

    .line 3
    :cond_11
    new-instance v0, Ls2/d;

    invoke-direct {v0}, Ls2/d;-><init>()V

    :goto_16
    sput-object v0, Ls2/c;->a:Ls2/d;

    const/4 v0, 0x0

    new-array v0, v0, [Lv2/a;

    .line 4
    sput-object v0, Ls2/c;->b:[Lv2/a;

    return-void
.end method
