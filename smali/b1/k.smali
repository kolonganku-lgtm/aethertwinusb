###### Class b1.k (b1.k)
.class public Lb1/k;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb1/k$a;
    }
.end annotation


# static fields
.field public static a:Lb1/g;

.field public static b:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Ljava/lang/ref/WeakReference<",
            "Lo/a<",
            "Landroid/view/ViewGroup;",
            "Ljava/util/ArrayList<",
            "Lb1/g;",
            ">;>;>;>;"
        }
    .end annotation
.end field

.field public static c:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroid/view/ViewGroup;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .registers 1

    .line 1
    new-instance v0, Lb1/a;

    invoke-direct {v0}, Lb1/a;-><init>()V

    sput-object v0, Lb1/k;->a:Lb1/g;

    .line 2
    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    sput-object v0, Lb1/k;->b:Ljava/lang/ThreadLocal;

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    sput-object v0, Lb1/k;->c:Ljava/util/ArrayList;

    return-void
.end method

.method public static a()Lo/a;
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lo/a<",
            "Landroid/view/ViewGroup;",
            "Ljava/util/ArrayList<",
            "Lb1/g;",
            ">;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lb1/k;->b:Ljava/lang/ThreadLocal;

    .line 2
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_13

    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lo/a;

    if-eqz v0, :cond_13

    return-object v0

    .line 4
    :cond_13
    new-instance v0, Lo/a;

    invoke-direct {v0}, Lo/a;-><init>()V

    .line 5
    new-instance v1, Ljava/lang/ref/WeakReference;

    invoke-direct {v1, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 6
    sget-object v2, Lb1/k;->b:Ljava/lang/ThreadLocal;

    invoke-virtual {v2, v1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    return-object v0
.end method

###### Class b1.k.a (b1.k$a)
.class public Lb1/k$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;
.implements Landroid/view/View$OnAttachStateChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb1/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public d:Lb1/g;

.field public e:Landroid/view/ViewGroup;


# direct methods
.method public constructor <init>(Lb1/g;Landroid/view/ViewGroup;)V
    .registers 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lb1/k$a;->d:Lb1/g;

    .line 3
    iput-object p2, p0, Lb1/k$a;->e:Landroid/view/ViewGroup;

    return-void
.end method


# virtual methods
.method public onPreDraw()Z
    .registers 20

    move-object/from16 v0, p0

    .line 1
    iget-object v1, v0, Lb1/k$a;->e:Landroid/view/ViewGroup;

    invoke-virtual {v1}, Landroid/view/ViewGroup;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 2
    iget-object v1, v0, Lb1/k$a;->e:Landroid/view/ViewGroup;

    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 3
    sget-object v1, Lb1/k;->c:Ljava/util/ArrayList;

    iget-object v2, v0, Lb1/k$a;->e:Landroid/view/ViewGroup;

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x1

    if-nez v1, :cond_1c

    return v2

    .line 4
    :cond_1c
    invoke-static {}, Lb1/k;->a()Lo/a;

    move-result-object v1

    .line 5
    iget-object v3, v0, Lb1/k$a;->e:Landroid/view/ViewGroup;

    invoke-virtual {v1, v3}, Lo/h;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/ArrayList;

    const/4 v4, 0x0

    if-nez v3, :cond_36

    .line 6
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 7
    iget-object v5, v0, Lb1/k$a;->e:Landroid/view/ViewGroup;

    invoke-virtual {v1, v5, v3}, Lo/h;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_42

    .line 8
    :cond_36
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v5

    if-lez v5, :cond_42

    .line 9
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    goto :goto_43

    :cond_42
    :goto_42
    move-object v5, v4

    .line 10
    :goto_43
    iget-object v6, v0, Lb1/k$a;->d:Lb1/g;

    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 11
    iget-object v3, v0, Lb1/k$a;->d:Lb1/g;

    new-instance v6, Lb1/k$a$a;

    invoke-direct {v6, v0, v1}, Lb1/k$a$a;-><init>(Lb1/k$a;Lo/a;)V

    invoke-virtual {v3, v6}, Lb1/g;->a(Lb1/g$d;)Lb1/g;

    .line 12
    iget-object v1, v0, Lb1/k$a;->d:Lb1/g;

    iget-object v3, v0, Lb1/k$a;->e:Landroid/view/ViewGroup;

    const/4 v6, 0x0

    invoke-virtual {v1, v3, v6}, Lb1/g;->i(Landroid/view/ViewGroup;Z)V

    if-eqz v5, :cond_72

    .line 13
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_60
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_72

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lb1/g;

    .line 14
    iget-object v5, v0, Lb1/k$a;->e:Landroid/view/ViewGroup;

    invoke-virtual {v3, v5}, Lb1/g;->y(Landroid/view/View;)V

    goto :goto_60

    .line 15
    :cond_72
    iget-object v1, v0, Lb1/k$a;->d:Lb1/g;

    iget-object v8, v0, Lb1/k$a;->e:Landroid/view/ViewGroup;

    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iput-object v3, v1, Lb1/g;->n:Ljava/util/ArrayList;

    .line 17
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iput-object v3, v1, Lb1/g;->o:Ljava/util/ArrayList;

    .line 18
    iget-object v3, v1, Lb1/g;->j:Lp/c;

    iget-object v5, v1, Lb1/g;->k:Lp/c;

    .line 19
    new-instance v7, Lo/a;

    iget-object v9, v3, Lp/c;->a:Ljava/lang/Object;

    check-cast v9, Lo/a;

    invoke-direct {v7, v9}, Lo/a;-><init>(Lo/h;)V

    .line 20
    new-instance v9, Lo/a;

    iget-object v10, v5, Lp/c;->a:Ljava/lang/Object;

    check-cast v10, Lo/a;

    invoke-direct {v9, v10}, Lo/a;-><init>(Lo/h;)V

    move v10, v6

    .line 21
    :goto_9e
    iget-object v11, v1, Lb1/g;->m:[I

    array-length v12, v11

    if-ge v10, v12, :cond_1ff

    .line 22
    aget v11, v11, v10

    if-eq v11, v2, :cond_1bf

    const/4 v12, 0x2

    if-eq v11, v12, :cond_16d

    const/4 v12, 0x3

    if-eq v11, v12, :cond_115

    const/4 v12, 0x4

    if-eq v11, v12, :cond_b3

    :cond_b0
    move-object/from16 v17, v3

    goto :goto_111

    .line 23
    :cond_b3
    iget-object v11, v3, Lp/c;->c:Ljava/lang/Object;

    check-cast v11, Lo/e;

    iget-object v12, v5, Lp/c;->c:Ljava/lang/Object;

    check-cast v12, Lo/e;

    .line 24
    invoke-virtual {v11}, Lo/e;->k()I

    move-result v13

    move v14, v6

    :goto_c0
    if-ge v14, v13, :cond_b0

    .line 25
    invoke-virtual {v11, v14}, Lo/e;->l(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Landroid/view/View;

    if-eqz v15, :cond_107

    .line 26
    invoke-virtual {v1, v15}, Lb1/g;->t(Landroid/view/View;)Z

    move-result v16

    if-eqz v16, :cond_107

    move-object/from16 v17, v3

    .line 27
    invoke-virtual {v11, v14}, Lo/e;->h(I)J

    move-result-wide v2

    invoke-virtual {v12, v2, v3}, Lo/e;->e(J)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/View;

    if-eqz v2, :cond_109

    .line 28
    invoke-virtual {v1, v2}, Lb1/g;->t(Landroid/view/View;)Z

    move-result v3

    if-eqz v3, :cond_109

    .line 29
    invoke-virtual {v7, v15, v4}, Lo/h;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    .line 30
    check-cast v3, Lb1/n;

    .line 31
    invoke-virtual {v9, v2, v4}, Lo/h;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v18

    .line 32
    move-object/from16 v6, v18

    check-cast v6, Lb1/n;

    if-eqz v3, :cond_109

    if-eqz v6, :cond_109

    .line 33
    iget-object v4, v1, Lb1/g;->n:Ljava/util/ArrayList;

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 34
    iget-object v3, v1, Lb1/g;->o:Ljava/util/ArrayList;

    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 35
    invoke-virtual {v7, v15}, Lo/h;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    invoke-virtual {v9, v2}, Lo/h;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_109

    :cond_107
    move-object/from16 v17, v3

    :cond_109
    :goto_109
    add-int/lit8 v14, v14, 0x1

    move-object/from16 v3, v17

    const/4 v2, 0x1

    const/4 v4, 0x0

    const/4 v6, 0x0

    goto :goto_c0

    :goto_111
    move-object/from16 v2, v17

    goto/16 :goto_1f5

    :cond_115
    move-object v2, v3

    .line 37
    iget-object v3, v2, Lp/c;->b:Ljava/lang/Object;

    check-cast v3, Landroid/util/SparseArray;

    iget-object v4, v5, Lp/c;->b:Ljava/lang/Object;

    check-cast v4, Landroid/util/SparseArray;

    .line 38
    invoke-virtual {v3}, Landroid/util/SparseArray;->size()I

    move-result v6

    const/4 v11, 0x0

    :goto_123
    if-ge v11, v6, :cond_1f5

    .line 39
    invoke-virtual {v3, v11}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Landroid/view/View;

    if-eqz v12, :cond_168

    .line 40
    invoke-virtual {v1, v12}, Lb1/g;->t(Landroid/view/View;)Z

    move-result v13

    if-eqz v13, :cond_168

    .line 41
    invoke-virtual {v3, v11}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v13

    invoke-virtual {v4, v13}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Landroid/view/View;

    if-eqz v13, :cond_168

    .line 42
    invoke-virtual {v1, v13}, Lb1/g;->t(Landroid/view/View;)Z

    move-result v14

    if-eqz v14, :cond_168

    const/4 v14, 0x0

    .line 43
    invoke-virtual {v7, v12, v14}, Lo/h;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v15

    .line 44
    check-cast v15, Lb1/n;

    .line 45
    invoke-virtual {v9, v13, v14}, Lo/h;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v17

    .line 46
    move-object/from16 v14, v17

    check-cast v14, Lb1/n;

    if-eqz v15, :cond_168

    if-eqz v14, :cond_168

    .line 47
    iget-object v0, v1, Lb1/g;->n:Ljava/util/ArrayList;

    invoke-virtual {v0, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 48
    iget-object v0, v1, Lb1/g;->o:Ljava/util/ArrayList;

    invoke-virtual {v0, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 49
    invoke-virtual {v7, v12}, Lo/h;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    invoke-virtual {v9, v13}, Lo/h;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_168
    add-int/lit8 v11, v11, 0x1

    move-object/from16 v0, p0

    goto :goto_123

    :cond_16d
    move-object v2, v3

    .line 51
    iget-object v0, v2, Lp/c;->d:Ljava/lang/Object;

    check-cast v0, Lo/a;

    iget-object v3, v5, Lp/c;->d:Ljava/lang/Object;

    check-cast v3, Lo/a;

    .line 52
    iget v4, v0, Lo/h;->f:I

    const/4 v6, 0x0

    :goto_179
    if-ge v6, v4, :cond_1f5

    .line 53
    invoke-virtual {v0, v6}, Lo/h;->s(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Landroid/view/View;

    if-eqz v11, :cond_1bc

    .line 54
    invoke-virtual {v1, v11}, Lb1/g;->t(Landroid/view/View;)Z

    move-result v12

    if-eqz v12, :cond_1bc

    .line 55
    invoke-virtual {v0, v6}, Lo/h;->p(I)Ljava/lang/Object;

    move-result-object v12

    invoke-virtual {v3, v12}, Lo/h;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Landroid/view/View;

    if-eqz v12, :cond_1bc

    .line 56
    invoke-virtual {v1, v12}, Lb1/g;->t(Landroid/view/View;)Z

    move-result v13

    if-eqz v13, :cond_1bc

    const/4 v13, 0x0

    .line 57
    invoke-virtual {v7, v11, v13}, Lo/h;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    .line 58
    check-cast v14, Lb1/n;

    .line 59
    invoke-virtual {v9, v12, v13}, Lo/h;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v15

    .line 60
    check-cast v15, Lb1/n;

    if-eqz v14, :cond_1bc

    if-eqz v15, :cond_1bc

    .line 61
    iget-object v13, v1, Lb1/g;->n:Ljava/util/ArrayList;

    invoke-virtual {v13, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 62
    iget-object v13, v1, Lb1/g;->o:Ljava/util/ArrayList;

    invoke-virtual {v13, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 63
    invoke-virtual {v7, v11}, Lo/h;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    invoke-virtual {v9, v12}, Lo/h;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1bc
    add-int/lit8 v6, v6, 0x1

    goto :goto_179

    :cond_1bf
    move-object v2, v3

    .line 65
    iget v0, v7, Lo/h;->f:I

    :cond_1c2
    :goto_1c2
    add-int/lit8 v0, v0, -0x1

    if-ltz v0, :cond_1f5

    .line 66
    invoke-virtual {v7, v0}, Lo/h;->p(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/view/View;

    if-eqz v3, :cond_1c2

    .line 67
    invoke-virtual {v1, v3}, Lb1/g;->t(Landroid/view/View;)Z

    move-result v4

    if-eqz v4, :cond_1c2

    .line 68
    invoke-virtual {v9, v3}, Lo/h;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lb1/n;

    if-eqz v3, :cond_1c2

    .line 69
    iget-object v4, v3, Lb1/n;->b:Landroid/view/View;

    invoke-virtual {v1, v4}, Lb1/g;->t(Landroid/view/View;)Z

    move-result v4

    if-eqz v4, :cond_1c2

    .line 70
    invoke-virtual {v7, v0}, Lo/h;->q(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lb1/n;

    .line 71
    iget-object v6, v1, Lb1/g;->n:Ljava/util/ArrayList;

    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 72
    iget-object v4, v1, Lb1/g;->o:Ljava/util/ArrayList;

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1c2

    :cond_1f5
    :goto_1f5
    add-int/lit8 v10, v10, 0x1

    move-object/from16 v0, p0

    move-object v3, v2

    const/4 v2, 0x1

    const/4 v4, 0x0

    const/4 v6, 0x0

    goto/16 :goto_9e

    :cond_1ff
    const/4 v0, 0x0

    .line 73
    :goto_200
    iget v2, v7, Lo/h;->f:I

    if-ge v0, v2, :cond_220

    .line 74
    invoke-virtual {v7, v0}, Lo/h;->s(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lb1/n;

    .line 75
    iget-object v3, v2, Lb1/n;->b:Landroid/view/View;

    invoke-virtual {v1, v3}, Lb1/g;->t(Landroid/view/View;)Z

    move-result v3

    if-eqz v3, :cond_21d

    .line 76
    iget-object v3, v1, Lb1/g;->n:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 77
    iget-object v2, v1, Lb1/g;->o:Ljava/util/ArrayList;

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_21d
    add-int/lit8 v0, v0, 0x1

    goto :goto_200

    :cond_220
    const/4 v0, 0x0

    .line 78
    :goto_221
    iget v2, v9, Lo/h;->f:I

    if-ge v0, v2, :cond_241

    .line 79
    invoke-virtual {v9, v0}, Lo/h;->s(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lb1/n;

    .line 80
    iget-object v3, v2, Lb1/n;->b:Landroid/view/View;

    invoke-virtual {v1, v3}, Lb1/g;->t(Landroid/view/View;)Z

    move-result v3

    if-eqz v3, :cond_23e

    .line 81
    iget-object v3, v1, Lb1/g;->o:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 82
    iget-object v2, v1, Lb1/g;->n:Ljava/util/ArrayList;

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_23e
    add-int/lit8 v0, v0, 0x1

    goto :goto_221

    .line 83
    :cond_241
    invoke-static {}, Lb1/g;->p()Lo/a;

    move-result-object v0

    .line 84
    iget v2, v0, Lo/h;->f:I

    .line 85
    sget-object v3, Lb1/p;->a:Lb1/v;

    .line 86
    invoke-virtual {v8}, Landroid/view/View;->getWindowId()Landroid/view/WindowId;

    move-result-object v3

    const/4 v4, 0x1

    sub-int/2addr v2, v4

    :goto_24f
    if-ltz v2, :cond_2c1

    .line 87
    invoke-virtual {v0, v2}, Lo/h;->p(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/animation/Animator;

    const/4 v5, 0x0

    if-eqz v4, :cond_2be

    .line 88
    invoke-virtual {v0, v4, v5}, Lo/h;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    .line 89
    check-cast v6, Lb1/g$b;

    if-eqz v6, :cond_2be

    .line 90
    iget-object v7, v6, Lb1/g$b;->a:Landroid/view/View;

    if-eqz v7, :cond_2be

    iget-object v7, v6, Lb1/g$b;->d:Lb1/z;

    .line 91
    instance-of v9, v7, Lb1/y;

    if-eqz v9, :cond_278

    check-cast v7, Lb1/y;

    iget-object v7, v7, Lb1/y;->a:Landroid/view/WindowId;

    invoke-virtual {v7, v3}, Landroid/view/WindowId;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_278

    const/4 v7, 0x1

    goto :goto_279

    :cond_278
    const/4 v7, 0x0

    :goto_279
    if-eqz v7, :cond_2be

    .line 92
    iget-object v7, v6, Lb1/g$b;->c:Lb1/n;

    .line 93
    iget-object v9, v6, Lb1/g$b;->a:Landroid/view/View;

    const/4 v10, 0x1

    .line 94
    invoke-virtual {v1, v9, v10}, Lb1/g;->r(Landroid/view/View;Z)Lb1/n;

    move-result-object v11

    .line 95
    invoke-virtual {v1, v9, v10}, Lb1/g;->o(Landroid/view/View;Z)Lb1/n;

    move-result-object v12

    if-nez v11, :cond_299

    if-nez v12, :cond_299

    .line 96
    iget-object v10, v1, Lb1/g;->k:Lp/c;

    iget-object v10, v10, Lp/c;->a:Ljava/lang/Object;

    check-cast v10, Lo/a;

    invoke-virtual {v10, v9}, Lo/h;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    move-object v12, v9

    check-cast v12, Lb1/n;

    :cond_299
    if-nez v11, :cond_29d

    if-eqz v12, :cond_2a7

    .line 97
    :cond_29d
    iget-object v6, v6, Lb1/g$b;->e:Lb1/g;

    .line 98
    invoke-virtual {v6, v7, v12}, Lb1/g;->s(Lb1/n;Lb1/n;)Z

    move-result v6

    if-eqz v6, :cond_2a7

    const/4 v6, 0x1

    goto :goto_2a8

    :cond_2a7
    const/4 v6, 0x0

    :goto_2a8
    if-eqz v6, :cond_2be

    .line 99
    invoke-virtual {v4}, Landroid/animation/Animator;->isRunning()Z

    move-result v6

    if-nez v6, :cond_2bb

    invoke-virtual {v4}, Landroid/animation/Animator;->isStarted()Z

    move-result v6

    if-eqz v6, :cond_2b7

    goto :goto_2bb

    .line 100
    :cond_2b7
    invoke-virtual {v0, v4}, Lo/h;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2be

    .line 101
    :cond_2bb
    :goto_2bb
    invoke-virtual {v4}, Landroid/animation/Animator;->cancel()V

    :cond_2be
    :goto_2be
    add-int/lit8 v2, v2, -0x1

    goto :goto_24f

    .line 102
    :cond_2c1
    iget-object v9, v1, Lb1/g;->j:Lp/c;

    iget-object v10, v1, Lb1/g;->k:Lp/c;

    iget-object v11, v1, Lb1/g;->n:Ljava/util/ArrayList;

    iget-object v12, v1, Lb1/g;->o:Ljava/util/ArrayList;

    move-object v7, v1

    invoke-virtual/range {v7 .. v12}, Lb1/g;->m(Landroid/view/ViewGroup;Lp/c;Lp/c;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 103
    invoke-virtual {v1}, Lb1/g;->z()V

    const/4 v0, 0x1

    return v0
.end method

.method public onViewAttachedToWindow(Landroid/view/View;)V
    .registers 2

    return-void
.end method

.method public onViewDetachedFromWindow(Landroid/view/View;)V
    .registers 4

    .line 1
    iget-object p1, p0, Lb1/k$a;->e:Landroid/view/ViewGroup;

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object p1

    invoke-virtual {p1, p0}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 2
    iget-object p1, p0, Lb1/k$a;->e:Landroid/view/ViewGroup;

    invoke-virtual {p1, p0}, Landroid/view/ViewGroup;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 3
    sget-object p1, Lb1/k;->c:Ljava/util/ArrayList;

    iget-object v0, p0, Lb1/k$a;->e:Landroid/view/ViewGroup;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 4
    invoke-static {}, Lb1/k;->a()Lo/a;

    move-result-object p1

    iget-object v0, p0, Lb1/k$a;->e:Landroid/view/ViewGroup;

    invoke-virtual {p1, v0}, Lo/h;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/ArrayList;

    if-eqz p1, :cond_3f

    .line 5
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-lez v0, :cond_3f

    .line 6
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_2d
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3f

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb1/g;

    .line 7
    iget-object v1, p0, Lb1/k$a;->e:Landroid/view/ViewGroup;

    invoke-virtual {v0, v1}, Lb1/g;->y(Landroid/view/View;)V

    goto :goto_2d

    .line 8
    :cond_3f
    iget-object p1, p0, Lb1/k$a;->d:Lb1/g;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Lb1/g;->j(Z)V

    return-void
.end method

###### Class b1.k.a.C0028a (b1.k$a$a)
.class public Lb1/k$a$a;
.super Lb1/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb1/k$a;->onPreDraw()Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lo/a;

.field public final synthetic b:Lb1/k$a;


# direct methods
.method public constructor <init>(Lb1/k$a;Lo/a;)V
    .registers 3

    .line 1
    iput-object p1, p0, Lb1/k$a$a;->b:Lb1/k$a;

    iput-object p2, p0, Lb1/k$a$a;->a:Lo/a;

    invoke-direct {p0}, Lb1/j;-><init>()V

    return-void
.end method


# virtual methods
.method public d(Lb1/g;)V
    .registers 4

    .line 1
    iget-object v0, p0, Lb1/k$a$a;->a:Lo/a;

    iget-object v1, p0, Lb1/k$a$a;->b:Lb1/k$a;

    iget-object v1, v1, Lb1/k$a;->e:Landroid/view/ViewGroup;

    invoke-virtual {v0, v1}, Lo/h;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/ArrayList;

    .line 2
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 3
    invoke-virtual {p1, p0}, Lb1/g;->w(Lb1/g$d;)Lb1/g;

    return-void
.end method
