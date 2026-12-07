###### Class androidx.navigation.e (androidx.navigation.e)
.class public final Landroidx/navigation/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/g;
.implements Landroidx/lifecycle/t;
.implements Landroidx/savedstate/c;


# instance fields
.field public final d:Landroidx/navigation/i;

.field public e:Landroid/os/Bundle;

.field public final f:Landroidx/lifecycle/h;

.field public final g:Landroidx/savedstate/b;

.field public final h:Ljava/util/UUID;

.field public i:Landroidx/lifecycle/d$c;

.field public j:Landroidx/lifecycle/d$c;

.field public k:Landroidx/navigation/g;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/navigation/i;Landroid/os/Bundle;Landroidx/lifecycle/g;Landroidx/navigation/g;)V
    .registers 14

    .line 1
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v6

    const/4 v7, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    .line 2
    invoke-direct/range {v0 .. v7}, Landroidx/navigation/e;-><init>(Landroid/content/Context;Landroidx/navigation/i;Landroid/os/Bundle;Landroidx/lifecycle/g;Landroidx/navigation/g;Ljava/util/UUID;Landroid/os/Bundle;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/navigation/i;Landroid/os/Bundle;Landroidx/lifecycle/g;Landroidx/navigation/g;Ljava/util/UUID;Landroid/os/Bundle;)V
    .registers 9

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance p1, Landroidx/lifecycle/h;

    invoke-direct {p1, p0}, Landroidx/lifecycle/h;-><init>(Landroidx/lifecycle/g;)V

    iput-object p1, p0, Landroidx/navigation/e;->f:Landroidx/lifecycle/h;

    .line 5
    new-instance p1, Landroidx/savedstate/b;

    invoke-direct {p1, p0}, Landroidx/savedstate/b;-><init>(Landroidx/savedstate/c;)V

    .line 6
    iput-object p1, p0, Landroidx/navigation/e;->g:Landroidx/savedstate/b;

    .line 7
    sget-object v0, Landroidx/lifecycle/d$c;->f:Landroidx/lifecycle/d$c;

    iput-object v0, p0, Landroidx/navigation/e;->i:Landroidx/lifecycle/d$c;

    .line 8
    sget-object v0, Landroidx/lifecycle/d$c;->h:Landroidx/lifecycle/d$c;

    iput-object v0, p0, Landroidx/navigation/e;->j:Landroidx/lifecycle/d$c;

    .line 9
    iput-object p6, p0, Landroidx/navigation/e;->h:Ljava/util/UUID;

    .line 10
    iput-object p2, p0, Landroidx/navigation/e;->d:Landroidx/navigation/i;

    .line 11
    iput-object p3, p0, Landroidx/navigation/e;->e:Landroid/os/Bundle;

    .line 12
    iput-object p5, p0, Landroidx/navigation/e;->k:Landroidx/navigation/g;

    .line 13
    invoke-virtual {p1, p7}, Landroidx/savedstate/b;->a(Landroid/os/Bundle;)V

    if-eqz p4, :cond_30

    .line 14
    invoke-interface {p4}, Landroidx/lifecycle/g;->a()Landroidx/lifecycle/d;

    move-result-object p1

    check-cast p1, Landroidx/lifecycle/h;

    .line 15
    iget-object p1, p1, Landroidx/lifecycle/h;->b:Landroidx/lifecycle/d$c;

    .line 16
    iput-object p1, p0, Landroidx/navigation/e;->i:Landroidx/lifecycle/d$c;

    :cond_30
    return-void
.end method


# virtual methods
.method public a()Landroidx/lifecycle/d;
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/navigation/e;->f:Landroidx/lifecycle/h;

    return-object v0
.end method

.method public b()V
    .registers 3

    .line 1
    iget-object v0, p0, Landroidx/navigation/e;->i:Landroidx/lifecycle/d$c;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    iget-object v1, p0, Landroidx/navigation/e;->j:Landroidx/lifecycle/d$c;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-ge v0, v1, :cond_16

    .line 2
    iget-object v0, p0, Landroidx/navigation/e;->f:Landroidx/lifecycle/h;

    iget-object v1, p0, Landroidx/navigation/e;->i:Landroidx/lifecycle/d$c;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/h;->i(Landroidx/lifecycle/d$c;)V

    goto :goto_1d

    .line 3
    :cond_16
    iget-object v0, p0, Landroidx/navigation/e;->f:Landroidx/lifecycle/h;

    iget-object v1, p0, Landroidx/navigation/e;->j:Landroidx/lifecycle/d$c;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/h;->i(Landroidx/lifecycle/d$c;)V

    :goto_1d
    return-void
.end method

.method public e()Landroidx/savedstate/a;
    .registers 2

    .line 1
    iget-object v0, p0, Landroidx/navigation/e;->g:Landroidx/savedstate/b;

    .line 2
    iget-object v0, v0, Landroidx/savedstate/b;->b:Landroidx/savedstate/a;

    return-object v0
.end method

.method public f()Landroidx/lifecycle/s;
    .registers 4

    .line 1
    iget-object v0, p0, Landroidx/navigation/e;->k:Landroidx/navigation/g;

    if-eqz v0, :cond_1b

    .line 2
    iget-object v1, p0, Landroidx/navigation/e;->h:Ljava/util/UUID;

    .line 3
    iget-object v2, v0, Landroidx/navigation/g;->b:Ljava/util/HashMap;

    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/lifecycle/s;

    if-nez v2, :cond_1a

    .line 4
    new-instance v2, Landroidx/lifecycle/s;

    invoke-direct {v2}, Landroidx/lifecycle/s;-><init>()V

    .line 5
    iget-object v0, v0, Landroidx/navigation/g;->b:Ljava/util/HashMap;

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1a
    return-object v2

    .line 6
    :cond_1b
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

###### Class androidx.navigation.e.a (androidx.navigation.e$a)
.class public synthetic Landroidx/navigation/e$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/navigation/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1009
    name = null
.end annotation


# static fields
.field public static final synthetic a:[I


# direct methods
.method public static constructor <clinit>()V
    .registers 3

    .line 1
    invoke-static {}, Landroidx/lifecycle/d$b;->values()[Landroidx/lifecycle/d$b;

    move-result-object v0

    array-length v0, v0

    new-array v0, v0, [I

    sput-object v0, Landroidx/navigation/e$a;->a:[I

    :try_start_9
    sget-object v1, Landroidx/lifecycle/d$b;->ON_CREATE:Landroidx/lifecycle/d$b;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x1

    aput v2, v0, v1
    :try_end_12
    .catch Ljava/lang/NoSuchFieldError; {:try_start_9 .. :try_end_12} :catch_12

    :catch_12
    :try_start_12
    sget-object v0, Landroidx/navigation/e$a;->a:[I

    sget-object v1, Landroidx/lifecycle/d$b;->ON_STOP:Landroidx/lifecycle/d$b;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x2

    aput v2, v0, v1
    :try_end_1d
    .catch Ljava/lang/NoSuchFieldError; {:try_start_12 .. :try_end_1d} :catch_1d

    :catch_1d
    :try_start_1d
    sget-object v0, Landroidx/navigation/e$a;->a:[I

    sget-object v1, Landroidx/lifecycle/d$b;->ON_START:Landroidx/lifecycle/d$b;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x3

    aput v2, v0, v1
    :try_end_28
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1d .. :try_end_28} :catch_28

    :catch_28
    :try_start_28
    sget-object v0, Landroidx/navigation/e$a;->a:[I

    sget-object v1, Landroidx/lifecycle/d$b;->ON_PAUSE:Landroidx/lifecycle/d$b;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x4

    aput v2, v0, v1
    :try_end_33
    .catch Ljava/lang/NoSuchFieldError; {:try_start_28 .. :try_end_33} :catch_33

    :catch_33
    :try_start_33
    sget-object v0, Landroidx/navigation/e$a;->a:[I

    sget-object v1, Landroidx/lifecycle/d$b;->ON_RESUME:Landroidx/lifecycle/d$b;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x5

    aput v2, v0, v1
    :try_end_3e
    .catch Ljava/lang/NoSuchFieldError; {:try_start_33 .. :try_end_3e} :catch_3e

    :catch_3e
    :try_start_3e
    sget-object v0, Landroidx/navigation/e$a;->a:[I

    sget-object v1, Landroidx/lifecycle/d$b;->ON_DESTROY:Landroidx/lifecycle/d$b;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x6

    aput v2, v0, v1
    :try_end_49
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3e .. :try_end_49} :catch_49

    :catch_49
    :try_start_49
    sget-object v0, Landroidx/navigation/e$a;->a:[I

    sget-object v1, Landroidx/lifecycle/d$b;->ON_ANY:Landroidx/lifecycle/d$b;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x7

    aput v2, v0, v1
    :try_end_54
    .catch Ljava/lang/NoSuchFieldError; {:try_start_49 .. :try_end_54} :catch_54

    :catch_54
    return-void
.end method
