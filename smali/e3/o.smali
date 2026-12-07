###### Class e3.o (e3.o)
.class public Le3/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnKeyListener;


# instance fields
.field public final synthetic d:Le3/p;


# direct methods
.method public constructor <init>(Le3/p;)V
    .registers 2

    .line 1
    iput-object p1, p0, Le3/o;->d:Le3/p;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onKey(Landroid/content/DialogInterface;ILandroid/view/KeyEvent;)Z
    .registers 5

    .line 1
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getAction()I

    move-result p1

    if-nez p1, :cond_d

    .line 2
    iget-object p1, p0, Le3/o;->d:Le3/p;

    invoke-virtual {p1, p2, p3}, Le3/p;->onKeyDown(ILandroid/view/KeyEvent;)Z

    move-result p1

    return p1

    .line 3
    :cond_d
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getAction()I

    move-result p1

    const/4 v0, 0x1

    if-ne p1, v0, :cond_1b

    .line 4
    iget-object p1, p0, Le3/o;->d:Le3/p;

    invoke-virtual {p1, p2, p3}, Le3/p;->onKeyUp(ILandroid/view/KeyEvent;)Z

    move-result p1

    return p1

    :cond_1b
    const/4 p1, 0x0

    return p1
.end method
