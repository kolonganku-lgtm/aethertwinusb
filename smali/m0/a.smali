###### Class m0.a (m0.a)
.class public abstract Lm0/a;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/widget/Filterable;
.implements Lm0/b$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lm0/a$b;,
        Lm0/a$a;
    }
.end annotation


# instance fields
.field public d:Z

.field public e:Z

.field public f:Landroid/database/Cursor;

.field public g:Landroid/content/Context;

.field public h:I

.field public i:Lm0/a$a;

.field public j:Landroid/database/DataSetObserver;

.field public k:Lm0/b;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/database/Cursor;Z)V
    .registers 8

    .line 1
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    const/4 v0, 0x1

    const/4 v1, 0x2

    if-eqz p3, :cond_9

    move p3, v0

    goto :goto_a

    :cond_9
    move p3, v1

    :goto_a
    and-int/lit8 v2, p3, 0x1

    const/4 v3, 0x0

    if-ne v2, v0, :cond_14

    or-int/lit8 p3, p3, 0x2

    .line 2
    iput-boolean v0, p0, Lm0/a;->e:Z

    goto :goto_16

    .line 3
    :cond_14
    iput-boolean v3, p0, Lm0/a;->e:Z

    :goto_16
    if-eqz p2, :cond_19

    goto :goto_1a

    :cond_19
    move v0, v3

    .line 4
    :goto_1a
    iput-object p2, p0, Lm0/a;->f:Landroid/database/Cursor;

    .line 5
    iput-boolean v0, p0, Lm0/a;->d:Z

    .line 6
    iput-object p1, p0, Lm0/a;->g:Landroid/content/Context;

    if-eqz v0, :cond_29

    const-string p1, "_id"

    .line 7
    invoke-interface {p2, p1}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    move-result p1

    goto :goto_2a

    :cond_29
    const/4 p1, -0x1

    :goto_2a
    iput p1, p0, Lm0/a;->h:I

    and-int/lit8 p1, p3, 0x2

    if-ne p1, v1, :cond_3f

    .line 8
    new-instance p1, Lm0/a$a;

    invoke-direct {p1, p0}, Lm0/a$a;-><init>(Lm0/a;)V

    iput-object p1, p0, Lm0/a;->i:Lm0/a$a;

    .line 9
    new-instance p1, Lm0/a$b;

    invoke-direct {p1, p0}, Lm0/a$b;-><init>(Lm0/a;)V

    iput-object p1, p0, Lm0/a;->j:Landroid/database/DataSetObserver;

    goto :goto_44

    :cond_3f
    const/4 p1, 0x0

    .line 10
    iput-object p1, p0, Lm0/a;->i:Lm0/a$a;

    .line 11
    iput-object p1, p0, Lm0/a;->j:Landroid/database/DataSetObserver;

    :goto_44
    if-eqz v0, :cond_54

    .line 12
    iget-object p1, p0, Lm0/a;->i:Lm0/a$a;

    if-eqz p1, :cond_4d

    invoke-interface {p2, p1}, Landroid/database/Cursor;->registerContentObserver(Landroid/database/ContentObserver;)V

    .line 13
    :cond_4d
    iget-object p1, p0, Lm0/a;->j:Landroid/database/DataSetObserver;

    if-eqz p1, :cond_54

    invoke-interface {p2, p1}, Landroid/database/Cursor;->registerDataSetObserver(Landroid/database/DataSetObserver;)V

    :cond_54
    return-void
.end method


# virtual methods
.method public abstract a(Landroid/view/View;Landroid/content/Context;Landroid/database/Cursor;)V
.end method

.method public b(Landroid/database/Cursor;)V
    .registers 4

    .line 1
    iget-object v0, p0, Lm0/a;->f:Landroid/database/Cursor;

    if-ne p1, v0, :cond_6

    const/4 v0, 0x0

    goto :goto_40

    :cond_6
    if-eqz v0, :cond_16

    .line 2
    iget-object v1, p0, Lm0/a;->i:Lm0/a$a;

    if-eqz v1, :cond_f

    invoke-interface {v0, v1}, Landroid/database/Cursor;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    .line 3
    :cond_f
    iget-object v1, p0, Lm0/a;->j:Landroid/database/DataSetObserver;

    if-eqz v1, :cond_16

    invoke-interface {v0, v1}, Landroid/database/Cursor;->unregisterDataSetObserver(Landroid/database/DataSetObserver;)V

    .line 4
    :cond_16
    iput-object p1, p0, Lm0/a;->f:Landroid/database/Cursor;

    if-eqz p1, :cond_37

    .line 5
    iget-object v1, p0, Lm0/a;->i:Lm0/a$a;

    if-eqz v1, :cond_21

    invoke-interface {p1, v1}, Landroid/database/Cursor;->registerContentObserver(Landroid/database/ContentObserver;)V

    .line 6
    :cond_21
    iget-object v1, p0, Lm0/a;->j:Landroid/database/DataSetObserver;

    if-eqz v1, :cond_28

    invoke-interface {p1, v1}, Landroid/database/Cursor;->registerDataSetObserver(Landroid/database/DataSetObserver;)V

    :cond_28
    const-string v1, "_id"

    .line 7
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    move-result p1

    iput p1, p0, Lm0/a;->h:I

    const/4 p1, 0x1

    .line 8
    iput-boolean p1, p0, Lm0/a;->d:Z

    .line 9
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    goto :goto_40

    :cond_37
    const/4 p1, -0x1

    .line 10
    iput p1, p0, Lm0/a;->h:I

    const/4 p1, 0x0

    .line 11
    iput-boolean p1, p0, Lm0/a;->d:Z

    .line 12
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetInvalidated()V

    :goto_40
    if-eqz v0, :cond_45

    .line 13
    invoke-interface {v0}, Landroid/database/Cursor;->close()V

    :cond_45
    return-void
.end method

.method public abstract c(Landroid/database/Cursor;)Ljava/lang/CharSequence;
.end method

.method public abstract d(Landroid/content/Context;Landroid/database/Cursor;Landroid/view/ViewGroup;)Landroid/view/View;
.end method

.method public getCount()I
    .registers 2

    .line 1
    iget-boolean v0, p0, Lm0/a;->d:Z

    if-eqz v0, :cond_d

    iget-object v0, p0, Lm0/a;->f:Landroid/database/Cursor;

    if-eqz v0, :cond_d

    .line 2
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    move-result v0

    return v0

    :cond_d
    const/4 v0, 0x0

    return v0
.end method

.method public getDropDownView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .registers 5

    .line 1
    iget-boolean v0, p0, Lm0/a;->d:Z

    if-eqz v0, :cond_1f

    .line 2
    iget-object v0, p0, Lm0/a;->f:Landroid/database/Cursor;

    invoke-interface {v0, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    if-nez p2, :cond_17

    .line 3
    move-object p1, p0

    check-cast p1, Lm0/c;

    .line 4
    iget-object p2, p1, Lm0/c;->n:Landroid/view/LayoutInflater;

    iget p1, p1, Lm0/c;->m:I

    const/4 v0, 0x0

    invoke-virtual {p2, p1, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p2

    .line 5
    :cond_17
    iget-object p1, p0, Lm0/a;->g:Landroid/content/Context;

    iget-object p3, p0, Lm0/a;->f:Landroid/database/Cursor;

    invoke-virtual {p0, p2, p1, p3}, Lm0/a;->a(Landroid/view/View;Landroid/content/Context;Landroid/database/Cursor;)V

    return-object p2

    :cond_1f
    const/4 p1, 0x0

    return-object p1
.end method

.method public getFilter()Landroid/widget/Filter;
    .registers 2

    .line 1
    iget-object v0, p0, Lm0/a;->k:Lm0/b;

    if-nez v0, :cond_b

    .line 2
    new-instance v0, Lm0/b;

    invoke-direct {v0, p0}, Lm0/b;-><init>(Lm0/b$a;)V

    iput-object v0, p0, Lm0/a;->k:Lm0/b;

    .line 3
    :cond_b
    iget-object v0, p0, Lm0/a;->k:Lm0/b;

    return-object v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .registers 3

    .line 1
    iget-boolean v0, p0, Lm0/a;->d:Z

    if-eqz v0, :cond_e

    iget-object v0, p0, Lm0/a;->f:Landroid/database/Cursor;

    if-eqz v0, :cond_e

    .line 2
    invoke-interface {v0, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 3
    iget-object p1, p0, Lm0/a;->f:Landroid/database/Cursor;

    return-object p1

    :cond_e
    const/4 p1, 0x0

    return-object p1
.end method

.method public getItemId(I)J
    .registers 5

    .line 1
    iget-boolean v0, p0, Lm0/a;->d:Z

    const-wide/16 v1, 0x0

    if-eqz v0, :cond_19

    iget-object v0, p0, Lm0/a;->f:Landroid/database/Cursor;

    if-eqz v0, :cond_19

    .line 2
    invoke-interface {v0, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    move-result p1

    if-eqz p1, :cond_19

    .line 3
    iget-object p1, p0, Lm0/a;->f:Landroid/database/Cursor;

    iget v0, p0, Lm0/a;->h:I

    invoke-interface {p1, v0}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v0

    return-wide v0

    :cond_19
    return-wide v1
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .registers 5

    .line 1
    iget-boolean v0, p0, Lm0/a;->d:Z

    if-eqz v0, :cond_35

    .line 2
    iget-object v0, p0, Lm0/a;->f:Landroid/database/Cursor;

    invoke-interface {v0, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    move-result v0

    if-eqz v0, :cond_1e

    if-nez p2, :cond_16

    .line 3
    iget-object p1, p0, Lm0/a;->g:Landroid/content/Context;

    iget-object p2, p0, Lm0/a;->f:Landroid/database/Cursor;

    invoke-virtual {p0, p1, p2, p3}, Lm0/a;->d(Landroid/content/Context;Landroid/database/Cursor;Landroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p2

    .line 4
    :cond_16
    iget-object p1, p0, Lm0/a;->g:Landroid/content/Context;

    iget-object p3, p0, Lm0/a;->f:Landroid/database/Cursor;

    invoke-virtual {p0, p2, p1, p3}, Lm0/a;->a(Landroid/view/View;Landroid/content/Context;Landroid/database/Cursor;)V

    return-object p2

    .line 5
    :cond_1e
    new-instance p2, Ljava/lang/IllegalStateException;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "couldn\'t move cursor to position "

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2

    .line 6
    :cond_35
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "this should only be called when the cursor is valid"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

###### Class m0.a.C0064a (m0.a$a)
.class public Lm0/a$a;
.super Landroid/database/ContentObserver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:Lm0/a;


# direct methods
.method public constructor <init>(Lm0/a;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lm0/a$a;->a:Lm0/a;

    .line 2
    new-instance p1, Landroid/os/Handler;

    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    invoke-direct {p0, p1}, Landroid/database/ContentObserver;-><init>(Landroid/os/Handler;)V

    return-void
.end method


# virtual methods
.method public deliverSelfNotifications()Z
    .registers 2

    const/4 v0, 0x1

    return v0
.end method

.method public onChange(Z)V
    .registers 3

    .line 1
    iget-object p1, p0, Lm0/a$a;->a:Lm0/a;

    .line 2
    iget-boolean v0, p1, Lm0/a;->e:Z

    if-eqz v0, :cond_18

    iget-object v0, p1, Lm0/a;->f:Landroid/database/Cursor;

    if-eqz v0, :cond_18

    invoke-interface {v0}, Landroid/database/Cursor;->isClosed()Z

    move-result v0

    if-nez v0, :cond_18

    .line 3
    iget-object v0, p1, Lm0/a;->f:Landroid/database/Cursor;

    invoke-interface {v0}, Landroid/database/Cursor;->requery()Z

    move-result v0

    iput-boolean v0, p1, Lm0/a;->d:Z

    :cond_18
    return-void
.end method

###### Class m0.a.b (m0.a$b)
.class public Lm0/a$b;
.super Landroid/database/DataSetObserver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final synthetic a:Lm0/a;


# direct methods
.method public constructor <init>(Lm0/a;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lm0/a$b;->a:Lm0/a;

    invoke-direct {p0}, Landroid/database/DataSetObserver;-><init>()V

    return-void
.end method


# virtual methods
.method public onChanged()V
    .registers 3

    .line 1
    iget-object v0, p0, Lm0/a$b;->a:Lm0/a;

    const/4 v1, 0x1

    iput-boolean v1, v0, Lm0/a;->d:Z

    .line 2
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    return-void
.end method

.method public onInvalidated()V
    .registers 3

    .line 1
    iget-object v0, p0, Lm0/a$b;->a:Lm0/a;

    const/4 v1, 0x0

    iput-boolean v1, v0, Lm0/a;->d:Z

    .line 2
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetInvalidated()V

    return-void
.end method
