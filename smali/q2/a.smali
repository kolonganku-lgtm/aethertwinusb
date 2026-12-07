###### Class q2.a (q2.a)
.class public Lq2/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq2/a$a;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

###### Class q2.a.C0073a (q2.a$a)
.class public final Lq2/a$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lq2/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:Ljava/lang/reflect/Method;


# direct methods
.method public static constructor <clinit>()V
    .registers 11

    .line 1
    const-class v0, Ljava/lang/Throwable;

    .line 2
    invoke-virtual {v0}, Ljava/lang/Class;->getMethods()[Ljava/lang/reflect/Method;

    move-result-object v1

    const-string v2, "throwableMethods"

    .line 3
    invoke-static {v1, v2}, Lg2/e;->c(Ljava/lang/Object;Ljava/lang/String;)V

    array-length v2, v1

    const/4 v3, 0x0

    move v4, v3

    :goto_e
    const-string v5, "it"

    const/4 v6, 0x0

    if-ge v4, v2, :cond_47

    aget-object v7, v1, v4

    .line 4
    invoke-static {v7, v5}, Lg2/e;->c(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v7}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v8

    const-string v9, "addSuppressed"

    invoke-static {v8, v9}, Lg2/e;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    const/4 v9, 0x1

    if-eqz v8, :cond_3f

    invoke-virtual {v7}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v8

    const-string v10, "it.parameterTypes"

    invoke-static {v8, v10}, Lg2/e;->c(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "$this$singleOrNull"

    .line 5
    invoke-static {v8, v10}, Lg2/e;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    array-length v10, v8

    if-ne v10, v9, :cond_38

    aget-object v6, v8, v3

    .line 7
    :cond_38
    invoke-static {v6, v0}, Lg2/e;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_3f

    goto :goto_40

    :cond_3f
    move v9, v3

    :goto_40
    if-eqz v9, :cond_44

    move-object v6, v7

    goto :goto_47

    :cond_44
    add-int/lit8 v4, v4, 0x1

    goto :goto_e

    .line 8
    :cond_47
    :goto_47
    sput-object v6, Lq2/a$a;->a:Ljava/lang/reflect/Method;

    .line 9
    array-length v0, v1

    :goto_4a
    if-ge v3, v0, :cond_61

    aget-object v2, v1, v3

    invoke-static {v2, v5}, Lg2/e;->c(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v2

    const-string v4, "getSuppressed"

    invoke-static {v2, v4}, Lg2/e;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_5e

    goto :goto_61

    :cond_5e
    add-int/lit8 v3, v3, 0x1

    goto :goto_4a

    :cond_61
    :goto_61
    return-void
.end method
