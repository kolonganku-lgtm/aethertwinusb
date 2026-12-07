###### Class xyz.aethersx2.android.a (xyz.aethersx2.android.a)
.class public Lxyz/aethersx2/android/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxyz/aethersx2/android/a$a;
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:I

.field public final c:Lxyz/aethersx2/android/a$a;

.field public d:Landroid/view/InputDevice;

.field public e:Landroid/content/SharedPreferences;

.field public f:Landroid/content/SharedPreferences$Editor;

.field public g:Ljava/lang/String;

.field public h:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;ILxyz/aethersx2/android/a$a;)V
    .registers 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lxyz/aethersx2/android/a;->a:Landroid/content/Context;

    .line 3
    iput p2, p0, Lxyz/aethersx2/android/a;->b:I

    .line 4
    iput-object p3, p0, Lxyz/aethersx2/android/a;->c:Lxyz/aethersx2/android/a$a;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;[II)V
    .registers 11

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/a;->d:Landroid/view/InputDevice;

    invoke-virtual {v0}, Landroid/view/InputDevice;->getMotionRanges()Ljava/util/List;

    move-result-object v0

    .line 2
    array-length v1, p2

    const/4 v2, 0x0

    move v3, v2

    :goto_9
    if-ge v3, v1, :cond_2a

    aget v4, p2, v3

    .line 3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_11
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_27

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroid/view/InputDevice$MotionRange;

    .line 4
    invoke-virtual {v6}, Landroid/view/InputDevice$MotionRange;->getAxis()I

    move-result v6

    if-ne v6, v4, :cond_11

    .line 5
    invoke-virtual {p0, p1, v4, p3}, Lxyz/aethersx2/android/a;->d(Ljava/lang/String;II)V

    return-void

    :cond_27
    add-int/lit8 v3, v3, 0x1

    goto :goto_9

    :cond_2a
    const/4 p2, 0x1

    new-array p2, p2, [Ljava/lang/Object;

    aput-object p1, p2, v2

    const-string p1, "No automatic bindings found for axis \'%s\'"

    .line 6
    invoke-virtual {p0, p1, p2}, Lxyz/aethersx2/android/a;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public final b(Ljava/lang/String;[I[[I)V
    .registers 13

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-eqz p3, :cond_31

    .line 1
    iget-object v2, p0, Lxyz/aethersx2/android/a;->d:Landroid/view/InputDevice;

    invoke-virtual {v2}, Landroid/view/InputDevice;->getMotionRanges()Ljava/util/List;

    move-result-object v2

    .line 2
    array-length v3, p3

    move v4, v1

    :goto_c
    if-ge v4, v3, :cond_31

    aget-object v5, p3, v4

    .line 3
    aget v6, v5, v1

    .line 4
    aget v5, v5, v0

    .line 5
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_18
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_2e

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroid/view/InputDevice$MotionRange;

    .line 6
    invoke-virtual {v8}, Landroid/view/InputDevice$MotionRange;->getAxis()I

    move-result v8

    if-ne v8, v6, :cond_18

    .line 7
    invoke-virtual {p0, p1, v6, v5}, Lxyz/aethersx2/android/a;->d(Ljava/lang/String;II)V

    return-void

    :cond_2e
    add-int/lit8 v4, v4, 0x1

    goto :goto_c

    .line 8
    :cond_31
    iget-object p3, p0, Lxyz/aethersx2/android/a;->d:Landroid/view/InputDevice;

    invoke-virtual {p3, p2}, Landroid/view/InputDevice;->hasKeys([I)[Z

    move-result-object p3

    move v2, v1

    .line 9
    :goto_38
    array-length v3, p3

    if-ge v2, v3, :cond_82

    .line 10
    aget-boolean v3, p3, v2

    if-eqz v3, :cond_7f

    .line 11
    aget p2, p2, v2

    const/4 p3, 0x3

    new-array p3, p3, [Ljava/lang/Object;

    aput-object p1, p3, v1

    .line 12
    invoke-static {p2}, Landroid/view/KeyEvent;->keyCodeToString(I)Ljava/lang/String;

    move-result-object v2

    aput-object v2, p3, v0

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/4 v3, 0x2

    aput-object v2, p3, v3

    const-string v2, "Binding button \'%s\' to key \'%s\' (%d)"

    invoke-virtual {p0, v2, p3}, Lxyz/aethersx2/android/a;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 13
    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Lxyz/aethersx2/android/a;->g:Ljava/lang/String;

    invoke-static {p3, v2, p1}, Landroidx/activity/b;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-array p3, v3, [Ljava/lang/Object;

    .line 14
    iget-object v2, p0, Lxyz/aethersx2/android/a;->d:Landroid/view/InputDevice;

    invoke-virtual {v2}, Landroid/view/InputDevice;->getDescriptor()Ljava/lang/String;

    move-result-object v2

    aput-object v2, p3, v1

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    aput-object p2, p3, v0

    const-string p2, "%s/Button%d"

    invoke-static {p2, p3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    .line 15
    iget-object p3, p0, Lxyz/aethersx2/android/a;->f:Landroid/content/SharedPreferences$Editor;

    invoke-interface {p3, p1, p2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    return-void

    :cond_7f
    add-int/lit8 v2, v2, 0x1

    goto :goto_38

    :cond_82
    new-array p2, v0, [Ljava/lang/Object;

    aput-object p1, p2, v1

    const-string p1, "No automatic bindings found for button \'%s\'"

    .line 16
    invoke-virtual {p0, p1, p2}, Lxyz/aethersx2/android/a;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public final varargs c(Ljava/lang/String;[Ljava/lang/Object;)V
    .registers 3

    .line 1
    invoke-static {p1, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "ControllerAutoMapper"

    invoke-static {p2, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public final d(Ljava/lang/String;II)V
    .registers 10

    if-gez p3, :cond_5

    const/16 p3, 0x2d

    goto :goto_7

    :cond_5
    const/16 p3, 0x2b

    :goto_7
    const/4 v0, 0x4

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    aput-object p1, v0, v1

    .line 1
    invoke-static {p2}, Landroid/view/MotionEvent;->axisToString(I)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x1

    aput-object v2, v0, v3

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/4 v4, 0x2

    aput-object v2, v0, v4

    invoke-static {p3}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    move-result-object v2

    const/4 v5, 0x3

    aput-object v2, v0, v5

    const-string v2, "Binding button \'%s\' to axis \'%s\' (%d) direction %c"

    invoke-virtual {p0, v2, v0}, Lxyz/aethersx2/android/a;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Lxyz/aethersx2/android/a;->g:Ljava/lang/String;

    invoke-static {v0, v2, p1}, Landroidx/activity/b;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-array v0, v5, [Ljava/lang/Object;

    .line 3
    iget-object v2, p0, Lxyz/aethersx2/android/a;->d:Landroid/view/InputDevice;

    invoke-virtual {v2}, Landroid/view/InputDevice;->getDescriptor()Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    invoke-static {p3}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    move-result-object p3

    aput-object p3, v0, v3

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    aput-object p2, v0, v4

    const-string p2, "%s/%cAxis%d"

    invoke-static {p2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    .line 4
    iget-object p3, p0, Lxyz/aethersx2/android/a;->f:Landroid/content/SharedPreferences$Editor;

    invoke-interface {p3, p1, p2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    return-void
.end method

###### Class xyz.aethersx2.android.a.InterfaceC0082a (xyz.aethersx2.android.a$a)
.class public interface abstract Lxyz/aethersx2/android/a$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "a"
.end annotation
