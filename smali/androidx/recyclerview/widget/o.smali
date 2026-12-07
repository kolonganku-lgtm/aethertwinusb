###### Class androidx.recyclerview.widget.o (androidx.recyclerview.widget.o)
.class public final Landroidx/recyclerview/widget/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/recyclerview/widget/o$b;,
        Landroidx/recyclerview/widget/o$c;
    }
.end annotation


# static fields
.field public static final h:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Landroidx/recyclerview/widget/o;",
            ">;"
        }
    .end annotation
.end field

.field public static i:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator<",
            "Landroidx/recyclerview/widget/o$c;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public d:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/recyclerview/widget/RecyclerView;",
            ">;"
        }
    .end annotation
.end field

.field public e:J

.field public f:J

.field public g:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/recyclerview/widget/o$c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .registers 1

    .line 1
    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    sput-object v0, Landroidx/recyclerview/widget/o;->h:Ljava/lang/ThreadLocal;

    .line 2
    new-instance v0, Landroidx/recyclerview/widget/o$a;

    invoke-direct {v0}, Landroidx/recyclerview/widget/o$a;-><init>()V

    sput-object v0, Landroidx/recyclerview/widget/o;->i:Ljava/util/Comparator;

    return-void
.end method

.method public constructor <init>()V
    .registers 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/recyclerview/widget/o;->d:Ljava/util/ArrayList;

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/recyclerview/widget/o;->g:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public a(Landroidx/recyclerview/widget/RecyclerView;II)V
    .registers 8

    .line 1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->isAttachedToWindow()Z

    move-result v0

    if-eqz v0, :cond_17

    .line 2
    iget-wide v0, p0, Landroidx/recyclerview/widget/o;->e:J

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-nez v0, :cond_17

    .line 3
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getNanoTime()J

    move-result-wide v0

    iput-wide v0, p0, Landroidx/recyclerview/widget/o;->e:J

    .line 4
    invoke-virtual {p1, p0}, Landroid/view/ViewGroup;->post(Ljava/lang/Runnable;)Z

    .line 5
    :cond_17
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView;->i0:Landroidx/recyclerview/widget/o$b;

    .line 6
    iput p2, p1, Landroidx/recyclerview/widget/o$b;->a:I

    .line 7
    iput p3, p1, Landroidx/recyclerview/widget/o$b;->b:I

    return-void
.end method

.method public b(J)V
    .registers 16

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/o;->d:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    move v2, v1

    move v3, v2

    :goto_9
    if-ge v2, v0, :cond_26

    .line 2
    iget-object v4, p0, Landroidx/recyclerview/widget/o;->d:Ljava/util/ArrayList;

    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroidx/recyclerview/widget/RecyclerView;

    .line 3
    invoke-virtual {v4}, Landroid/view/ViewGroup;->getWindowVisibility()I

    move-result v5

    if-nez v5, :cond_23

    .line 4
    iget-object v5, v4, Landroidx/recyclerview/widget/RecyclerView;->i0:Landroidx/recyclerview/widget/o$b;

    invoke-virtual {v5, v4, v1}, Landroidx/recyclerview/widget/o$b;->b(Landroidx/recyclerview/widget/RecyclerView;Z)V

    .line 5
    iget-object v4, v4, Landroidx/recyclerview/widget/RecyclerView;->i0:Landroidx/recyclerview/widget/o$b;

    iget v4, v4, Landroidx/recyclerview/widget/o$b;->d:I

    add-int/2addr v3, v4

    :cond_23
    add-int/lit8 v2, v2, 0x1

    goto :goto_9

    .line 6
    :cond_26
    iget-object v2, p0, Landroidx/recyclerview/widget/o;->g:Ljava/util/ArrayList;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->ensureCapacity(I)V

    move v2, v1

    move v3, v2

    :goto_2d
    const/4 v4, 0x1

    if-ge v2, v0, :cond_8f

    .line 7
    iget-object v5, p0, Landroidx/recyclerview/widget/o;->d:Ljava/util/ArrayList;

    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/recyclerview/widget/RecyclerView;

    .line 8
    invoke-virtual {v5}, Landroid/view/ViewGroup;->getWindowVisibility()I

    move-result v6

    if-eqz v6, :cond_3f

    goto :goto_8c

    .line 9
    :cond_3f
    iget-object v6, v5, Landroidx/recyclerview/widget/RecyclerView;->i0:Landroidx/recyclerview/widget/o$b;

    .line 10
    iget v7, v6, Landroidx/recyclerview/widget/o$b;->a:I

    invoke-static {v7}, Ljava/lang/Math;->abs(I)I

    move-result v7

    iget v8, v6, Landroidx/recyclerview/widget/o$b;->b:I

    .line 11
    invoke-static {v8}, Ljava/lang/Math;->abs(I)I

    move-result v8

    add-int/2addr v8, v7

    move v7, v1

    .line 12
    :goto_4f
    iget v9, v6, Landroidx/recyclerview/widget/o$b;->d:I

    mul-int/lit8 v9, v9, 0x2

    if-ge v7, v9, :cond_8c

    .line 13
    iget-object v9, p0, Landroidx/recyclerview/widget/o;->g:Ljava/util/ArrayList;

    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    move-result v9

    if-lt v3, v9, :cond_68

    .line 14
    new-instance v9, Landroidx/recyclerview/widget/o$c;

    invoke-direct {v9}, Landroidx/recyclerview/widget/o$c;-><init>()V

    .line 15
    iget-object v10, p0, Landroidx/recyclerview/widget/o;->g:Ljava/util/ArrayList;

    invoke-virtual {v10, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_70

    .line 16
    :cond_68
    iget-object v9, p0, Landroidx/recyclerview/widget/o;->g:Ljava/util/ArrayList;

    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Landroidx/recyclerview/widget/o$c;

    .line 17
    :goto_70
    iget-object v10, v6, Landroidx/recyclerview/widget/o$b;->c:[I

    add-int/lit8 v11, v7, 0x1

    aget v11, v10, v11

    if-gt v11, v8, :cond_7a

    move v12, v4

    goto :goto_7b

    :cond_7a
    move v12, v1

    .line 18
    :goto_7b
    iput-boolean v12, v9, Landroidx/recyclerview/widget/o$c;->a:Z

    .line 19
    iput v8, v9, Landroidx/recyclerview/widget/o$c;->b:I

    .line 20
    iput v11, v9, Landroidx/recyclerview/widget/o$c;->c:I

    .line 21
    iput-object v5, v9, Landroidx/recyclerview/widget/o$c;->d:Landroidx/recyclerview/widget/RecyclerView;

    .line 22
    aget v10, v10, v7

    iput v10, v9, Landroidx/recyclerview/widget/o$c;->e:I

    add-int/lit8 v3, v3, 0x1

    add-int/lit8 v7, v7, 0x2

    goto :goto_4f

    :cond_8c
    :goto_8c
    add-int/lit8 v2, v2, 0x1

    goto :goto_2d

    .line 23
    :cond_8f
    iget-object v0, p0, Landroidx/recyclerview/widget/o;->g:Ljava/util/ArrayList;

    sget-object v2, Landroidx/recyclerview/widget/o;->i:Ljava/util/Comparator;

    invoke-static {v0, v2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    move v0, v1

    .line 24
    :goto_97
    iget-object v2, p0, Landroidx/recyclerview/widget/o;->g:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-ge v0, v2, :cond_137

    .line 25
    iget-object v2, p0, Landroidx/recyclerview/widget/o;->g:Ljava/util/ArrayList;

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/recyclerview/widget/o$c;

    .line 26
    iget-object v3, v2, Landroidx/recyclerview/widget/o$c;->d:Landroidx/recyclerview/widget/RecyclerView;

    if-nez v3, :cond_ad

    goto/16 :goto_137

    .line 27
    :cond_ad
    iget-boolean v5, v2, Landroidx/recyclerview/widget/o$c;->a:Z

    if-eqz v5, :cond_b7

    const-wide v5, 0x7fffffffffffffffL

    goto :goto_b8

    :cond_b7
    move-wide v5, p1

    .line 28
    :goto_b8
    iget v7, v2, Landroidx/recyclerview/widget/o$c;->e:I

    invoke-virtual {p0, v3, v7, v5, v6}, Landroidx/recyclerview/widget/o;->c(Landroidx/recyclerview/widget/RecyclerView;IJ)Landroidx/recyclerview/widget/RecyclerView$b0;

    move-result-object v3

    if-eqz v3, :cond_128

    .line 29
    iget-object v5, v3, Landroidx/recyclerview/widget/RecyclerView$b0;->e:Ljava/lang/ref/WeakReference;

    if-eqz v5, :cond_128

    .line 30
    invoke-virtual {v3}, Landroidx/recyclerview/widget/RecyclerView$b0;->j()Z

    move-result v5

    if-eqz v5, :cond_128

    .line 31
    invoke-virtual {v3}, Landroidx/recyclerview/widget/RecyclerView$b0;->k()Z

    move-result v5

    if-nez v5, :cond_128

    .line 32
    iget-object v3, v3, Landroidx/recyclerview/widget/RecyclerView$b0;->e:Ljava/lang/ref/WeakReference;

    invoke-virtual {v3}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/recyclerview/widget/RecyclerView;

    if-nez v3, :cond_db

    goto :goto_128

    .line 33
    :cond_db
    iget-boolean v5, v3, Landroidx/recyclerview/widget/RecyclerView;->F:Z

    if-eqz v5, :cond_ea

    iget-object v5, v3, Landroidx/recyclerview/widget/RecyclerView;->h:Landroidx/recyclerview/widget/c;

    .line 34
    invoke-virtual {v5}, Landroidx/recyclerview/widget/c;->h()I

    move-result v5

    if-eqz v5, :cond_ea

    .line 35
    invoke-virtual {v3}, Landroidx/recyclerview/widget/RecyclerView;->b0()V

    .line 36
    :cond_ea
    iget-object v5, v3, Landroidx/recyclerview/widget/RecyclerView;->i0:Landroidx/recyclerview/widget/o$b;

    .line 37
    invoke-virtual {v5, v3, v4}, Landroidx/recyclerview/widget/o$b;->b(Landroidx/recyclerview/widget/RecyclerView;Z)V

    .line 38
    iget v6, v5, Landroidx/recyclerview/widget/o$b;->d:I

    if-eqz v6, :cond_128

    :try_start_f3
    const-string v6, "RV Nested Prefetch"

    .line 39
    sget v7, Le0/b;->a:I

    .line 40
    invoke-static {v6}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 41
    iget-object v6, v3, Landroidx/recyclerview/widget/RecyclerView;->j0:Landroidx/recyclerview/widget/RecyclerView$y;

    iget-object v7, v3, Landroidx/recyclerview/widget/RecyclerView;->o:Landroidx/recyclerview/widget/RecyclerView$e;

    .line 42
    iput v4, v6, Landroidx/recyclerview/widget/RecyclerView$y;->d:I

    .line 43
    invoke-virtual {v7}, Landroidx/recyclerview/widget/RecyclerView$e;->c()I

    move-result v7

    iput v7, v6, Landroidx/recyclerview/widget/RecyclerView$y;->e:I

    .line 44
    iput-boolean v1, v6, Landroidx/recyclerview/widget/RecyclerView$y;->g:Z

    .line 45
    iput-boolean v1, v6, Landroidx/recyclerview/widget/RecyclerView$y;->h:Z

    .line 46
    iput-boolean v1, v6, Landroidx/recyclerview/widget/RecyclerView$y;->i:Z

    move v6, v1

    .line 47
    :goto_10d
    iget v7, v5, Landroidx/recyclerview/widget/o$b;->d:I

    mul-int/lit8 v7, v7, 0x2

    if-ge v6, v7, :cond_11d

    .line 48
    iget-object v7, v5, Landroidx/recyclerview/widget/o$b;->c:[I

    aget v7, v7, v6

    .line 49
    invoke-virtual {p0, v3, v7, p1, p2}, Landroidx/recyclerview/widget/o;->c(Landroidx/recyclerview/widget/RecyclerView;IJ)Landroidx/recyclerview/widget/RecyclerView$b0;
    :try_end_11a
    .catchall {:try_start_f3 .. :try_end_11a} :catchall_121

    add-int/lit8 v6, v6, 0x2

    goto :goto_10d

    .line 50
    :cond_11d
    invoke-static {}, Landroid/os/Trace;->endSection()V

    goto :goto_128

    :catchall_121
    move-exception p1

    .line 51
    sget p2, Le0/b;->a:I

    .line 52
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 53
    throw p1

    .line 54
    :cond_128
    :goto_128
    iput-boolean v1, v2, Landroidx/recyclerview/widget/o$c;->a:Z

    .line 55
    iput v1, v2, Landroidx/recyclerview/widget/o$c;->b:I

    .line 56
    iput v1, v2, Landroidx/recyclerview/widget/o$c;->c:I

    const/4 v3, 0x0

    .line 57
    iput-object v3, v2, Landroidx/recyclerview/widget/o$c;->d:Landroidx/recyclerview/widget/RecyclerView;

    .line 58
    iput v1, v2, Landroidx/recyclerview/widget/o$c;->e:I

    add-int/lit8 v0, v0, 0x1

    goto/16 :goto_97

    :cond_137
    :goto_137
    return-void
.end method

.method public final c(Landroidx/recyclerview/widget/RecyclerView;IJ)Landroidx/recyclerview/widget/RecyclerView$b0;
    .registers 10

    .line 1
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView;->h:Landroidx/recyclerview/widget/c;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/c;->h()I

    move-result v0

    const/4 v1, 0x0

    move v2, v1

    :goto_8
    if-ge v2, v0, :cond_23

    .line 2
    iget-object v3, p1, Landroidx/recyclerview/widget/RecyclerView;->h:Landroidx/recyclerview/widget/c;

    invoke-virtual {v3, v2}, Landroidx/recyclerview/widget/c;->g(I)Landroid/view/View;

    move-result-object v3

    .line 3
    invoke-static {v3}, Landroidx/recyclerview/widget/RecyclerView;->K(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$b0;

    move-result-object v3

    .line 4
    iget v4, v3, Landroidx/recyclerview/widget/RecyclerView$b0;->f:I

    if-ne v4, p2, :cond_20

    invoke-virtual {v3}, Landroidx/recyclerview/widget/RecyclerView$b0;->k()Z

    move-result v3

    if-nez v3, :cond_20

    const/4 v0, 0x1

    goto :goto_24

    :cond_20
    add-int/lit8 v2, v2, 0x1

    goto :goto_8

    :cond_23
    move v0, v1

    :goto_24
    if-eqz v0, :cond_28

    const/4 p1, 0x0

    return-object p1

    .line 5
    :cond_28
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView;->e:Landroidx/recyclerview/widget/RecyclerView$t;

    .line 6
    :try_start_2a
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->U()V

    .line 7
    invoke-virtual {v0, p2, v1, p3, p4}, Landroidx/recyclerview/widget/RecyclerView$t;->j(IZJ)Landroidx/recyclerview/widget/RecyclerView$b0;

    move-result-object p2

    if-eqz p2, :cond_48

    .line 8
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$b0;->j()Z

    move-result p3

    if-eqz p3, :cond_45

    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$b0;->k()Z

    move-result p3

    if-nez p3, :cond_45

    .line 9
    iget-object p3, p2, Landroidx/recyclerview/widget/RecyclerView$b0;->d:Landroid/view/View;

    invoke-virtual {v0, p3}, Landroidx/recyclerview/widget/RecyclerView$t;->g(Landroid/view/View;)V

    goto :goto_48

    .line 10
    :cond_45
    invoke-virtual {v0, p2, v1}, Landroidx/recyclerview/widget/RecyclerView$t;->a(Landroidx/recyclerview/widget/RecyclerView$b0;Z)V
    :try_end_48
    .catchall {:try_start_2a .. :try_end_48} :catchall_4c

    .line 11
    :cond_48
    :goto_48
    invoke-virtual {p1, v1}, Landroidx/recyclerview/widget/RecyclerView;->V(Z)V

    return-object p2

    :catchall_4c
    move-exception p2

    invoke-virtual {p1, v1}, Landroidx/recyclerview/widget/RecyclerView;->V(Z)V

    .line 12
    throw p2
.end method

.method public run()V
    .registers 9

    const-wide/16 v0, 0x0

    :try_start_2
    const-string v2, "RV Prefetch"

    .line 1
    sget v3, Le0/b;->a:I

    .line 2
    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 3
    iget-object v2, p0, Landroidx/recyclerview/widget/o;->d:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2
    :try_end_f
    .catchall {:try_start_2 .. :try_end_f} :catchall_56

    if-eqz v2, :cond_17

    .line 4
    iput-wide v0, p0, Landroidx/recyclerview/widget/o;->e:J

    .line 5
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    .line 6
    :cond_17
    :try_start_17
    iget-object v2, p0, Landroidx/recyclerview/widget/o;->d:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v3, 0x0

    move-wide v4, v0

    :goto_1f
    if-ge v3, v2, :cond_3a

    .line 7
    iget-object v6, p0, Landroidx/recyclerview/widget/o;->d:Ljava/util/ArrayList;

    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroidx/recyclerview/widget/RecyclerView;

    .line 8
    invoke-virtual {v6}, Landroid/view/ViewGroup;->getWindowVisibility()I

    move-result v7

    if-nez v7, :cond_37

    .line 9
    invoke-virtual {v6}, Landroid/view/ViewGroup;->getDrawingTime()J

    move-result-wide v6

    invoke-static {v6, v7, v4, v5}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v4
    :try_end_37
    .catchall {:try_start_17 .. :try_end_37} :catchall_56

    :cond_37
    add-int/lit8 v3, v3, 0x1

    goto :goto_1f

    :cond_3a
    cmp-long v2, v4, v0

    if-nez v2, :cond_44

    .line 10
    iput-wide v0, p0, Landroidx/recyclerview/widget/o;->e:J

    .line 11
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    .line 12
    :cond_44
    :try_start_44
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v2, v4, v5}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    move-result-wide v2

    iget-wide v4, p0, Landroidx/recyclerview/widget/o;->f:J

    add-long/2addr v2, v4

    .line 13
    invoke-virtual {p0, v2, v3}, Landroidx/recyclerview/widget/o;->b(J)V
    :try_end_50
    .catchall {:try_start_44 .. :try_end_50} :catchall_56

    .line 14
    iput-wide v0, p0, Landroidx/recyclerview/widget/o;->e:J

    .line 15
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :catchall_56
    move-exception v2

    .line 16
    iput-wide v0, p0, Landroidx/recyclerview/widget/o;->e:J

    .line 17
    sget v0, Le0/b;->a:I

    .line 18
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 19
    throw v2
.end method

###### Class androidx.recyclerview.widget.o.a (androidx.recyclerview.widget.o$a)
.class public final Landroidx/recyclerview/widget/o$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Landroidx/recyclerview/widget/o$c;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .registers 9

    .line 1
    check-cast p1, Landroidx/recyclerview/widget/o$c;

    check-cast p2, Landroidx/recyclerview/widget/o$c;

    .line 2
    iget-object v0, p1, Landroidx/recyclerview/widget/o$c;->d:Landroidx/recyclerview/widget/RecyclerView;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_c

    move v3, v2

    goto :goto_d

    :cond_c
    move v3, v1

    :goto_d
    iget-object v4, p2, Landroidx/recyclerview/widget/o$c;->d:Landroidx/recyclerview/widget/RecyclerView;

    if-nez v4, :cond_13

    move v4, v2

    goto :goto_14

    :cond_13
    move v4, v1

    :goto_14
    const/4 v5, -0x1

    if-eq v3, v4, :cond_1d

    if-nez v0, :cond_1b

    :cond_19
    move v1, v2

    goto :goto_37

    :cond_1b
    :goto_1b
    move v1, v5

    goto :goto_37

    .line 3
    :cond_1d
    iget-boolean v0, p1, Landroidx/recyclerview/widget/o$c;->a:Z

    iget-boolean v3, p2, Landroidx/recyclerview/widget/o$c;->a:Z

    if-eq v0, v3, :cond_26

    if-eqz v0, :cond_19

    goto :goto_1b

    .line 4
    :cond_26
    iget v0, p2, Landroidx/recyclerview/widget/o$c;->b:I

    iget v2, p1, Landroidx/recyclerview/widget/o$c;->b:I

    sub-int/2addr v0, v2

    if-eqz v0, :cond_2f

    move v1, v0

    goto :goto_37

    .line 5
    :cond_2f
    iget p1, p1, Landroidx/recyclerview/widget/o$c;->c:I

    iget p2, p2, Landroidx/recyclerview/widget/o$c;->c:I

    sub-int/2addr p1, p2

    if-eqz p1, :cond_37

    move v1, p1

    :cond_37
    :goto_37
    return v1
.end method

###### Class androidx.recyclerview.widget.o.b (androidx.recyclerview.widget.o$b)
.class public Landroidx/recyclerview/widget/o$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/recyclerview/widget/RecyclerView$m$c;


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "VisibleForTests"
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public a:I

.field public b:I

.field public c:[I

.field public d:I


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(II)V
    .registers 8

    if-ltz p1, :cond_3b

    if-ltz p2, :cond_33

    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/o$b;->d:I

    mul-int/lit8 v0, v0, 0x2

    .line 2
    iget-object v1, p0, Landroidx/recyclerview/widget/o$b;->c:[I

    if-nez v1, :cond_16

    const/4 v1, 0x4

    new-array v1, v1, [I

    .line 3
    iput-object v1, p0, Landroidx/recyclerview/widget/o$b;->c:[I

    const/4 v2, -0x1

    .line 4
    invoke-static {v1, v2}, Ljava/util/Arrays;->fill([II)V

    goto :goto_24

    .line 5
    :cond_16
    array-length v2, v1

    if-lt v0, v2, :cond_24

    mul-int/lit8 v2, v0, 0x2

    .line 6
    new-array v2, v2, [I

    iput-object v2, p0, Landroidx/recyclerview/widget/o$b;->c:[I

    .line 7
    array-length v3, v1

    const/4 v4, 0x0

    invoke-static {v1, v4, v2, v4, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 8
    :cond_24
    :goto_24
    iget-object v1, p0, Landroidx/recyclerview/widget/o$b;->c:[I

    aput p1, v1, v0

    add-int/lit8 v0, v0, 0x1

    .line 9
    aput p2, v1, v0

    .line 10
    iget p1, p0, Landroidx/recyclerview/widget/o$b;->d:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Landroidx/recyclerview/widget/o$b;->d:I

    return-void

    .line 11
    :cond_33
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Pixel distance must be non-negative"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 12
    :cond_3b
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Layout positions must be non-negative"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public b(Landroidx/recyclerview/widget/RecyclerView;Z)V
    .registers 7

    const/4 v0, 0x0

    .line 1
    iput v0, p0, Landroidx/recyclerview/widget/o$b;->d:I

    .line 2
    iget-object v0, p0, Landroidx/recyclerview/widget/o$b;->c:[I

    if-eqz v0, :cond_b

    const/4 v1, -0x1

    .line 3
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([II)V

    .line 4
    :cond_b
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView;->p:Landroidx/recyclerview/widget/RecyclerView$m;

    .line 5
    iget-object v1, p1, Landroidx/recyclerview/widget/RecyclerView;->o:Landroidx/recyclerview/widget/RecyclerView$e;

    if-eqz v1, :cond_49

    if-eqz v0, :cond_49

    .line 6
    iget-boolean v1, v0, Landroidx/recyclerview/widget/RecyclerView$m;->i:Z

    if-eqz v1, :cond_49

    if-eqz p2, :cond_2b

    .line 7
    iget-object v1, p1, Landroidx/recyclerview/widget/RecyclerView;->g:Landroidx/recyclerview/widget/a;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/a;->g()Z

    move-result v1

    if-nez v1, :cond_3a

    .line 8
    iget-object v1, p1, Landroidx/recyclerview/widget/RecyclerView;->o:Landroidx/recyclerview/widget/RecyclerView$e;

    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView$e;->c()I

    move-result v1

    invoke-virtual {v0, v1, p0}, Landroidx/recyclerview/widget/RecyclerView$m;->j(ILandroidx/recyclerview/widget/RecyclerView$m$c;)V

    goto :goto_3a

    .line 9
    :cond_2b
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->N()Z

    move-result v1

    if-nez v1, :cond_3a

    .line 10
    iget v1, p0, Landroidx/recyclerview/widget/o$b;->a:I

    iget v2, p0, Landroidx/recyclerview/widget/o$b;->b:I

    iget-object v3, p1, Landroidx/recyclerview/widget/RecyclerView;->j0:Landroidx/recyclerview/widget/RecyclerView$y;

    invoke-virtual {v0, v1, v2, v3, p0}, Landroidx/recyclerview/widget/RecyclerView$m;->i(IILandroidx/recyclerview/widget/RecyclerView$y;Landroidx/recyclerview/widget/RecyclerView$m$c;)V

    .line 11
    :cond_3a
    :goto_3a
    iget v1, p0, Landroidx/recyclerview/widget/o$b;->d:I

    iget v2, v0, Landroidx/recyclerview/widget/RecyclerView$m;->j:I

    if-le v1, v2, :cond_49

    .line 12
    iput v1, v0, Landroidx/recyclerview/widget/RecyclerView$m;->j:I

    .line 13
    iput-boolean p2, v0, Landroidx/recyclerview/widget/RecyclerView$m;->k:Z

    .line 14
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView;->e:Landroidx/recyclerview/widget/RecyclerView$t;

    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$t;->l()V

    :cond_49
    return-void
.end method

.method public c(I)Z
    .registers 6

    .line 1
    iget-object v0, p0, Landroidx/recyclerview/widget/o$b;->c:[I

    const/4 v1, 0x0

    if-eqz v0, :cond_17

    .line 2
    iget v0, p0, Landroidx/recyclerview/widget/o$b;->d:I

    mul-int/lit8 v0, v0, 0x2

    move v2, v1

    :goto_a
    if-ge v2, v0, :cond_17

    .line 3
    iget-object v3, p0, Landroidx/recyclerview/widget/o$b;->c:[I

    aget v3, v3, v2

    if-ne v3, p1, :cond_14

    const/4 p1, 0x1

    return p1

    :cond_14
    add-int/lit8 v2, v2, 0x2

    goto :goto_a

    :cond_17
    return v1
.end method

###### Class androidx.recyclerview.widget.o.c (androidx.recyclerview.widget.o$c)
.class public Landroidx/recyclerview/widget/o$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# instance fields
.field public a:Z

.field public b:I

.field public c:I

.field public d:Landroidx/recyclerview/widget/RecyclerView;

.field public e:I


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
