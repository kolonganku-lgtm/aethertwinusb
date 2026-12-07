###### Class j1.a (j1.a)
.class public Lj1/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Li0/k;


# instance fields
.field public final synthetic a:Lcom/google/android/material/appbar/AppBarLayout;


# direct methods
.method public constructor <init>(Lcom/google/android/material/appbar/AppBarLayout;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lj1/a;->a:Lcom/google/android/material/appbar/AppBarLayout;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;Li0/v;)Li0/v;
    .registers 5

    .line 1
    iget-object p1, p0, Lj1/a;->a:Lcom/google/android/material/appbar/AppBarLayout;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    sget-object v0, Li0/o;->a:Ljava/util/WeakHashMap;

    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getFitsSystemWindows()Z

    move-result v0

    if-eqz v0, :cond_f

    move-object v0, p2

    goto :goto_10

    :cond_f
    const/4 v0, 0x0

    .line 4
    :goto_10
    iget-object v1, p1, Lcom/google/android/material/appbar/AppBarLayout;->j:Li0/v;

    .line 5
    invoke-static {v1, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_20

    .line 6
    iput-object v0, p1, Lcom/google/android/material/appbar/AppBarLayout;->j:Li0/v;

    .line 7
    invoke-virtual {p1}, Lcom/google/android/material/appbar/AppBarLayout;->f()V

    .line 8
    invoke-virtual {p1}, Landroid/widget/LinearLayout;->requestLayout()V

    :cond_20
    return-object p2
.end method
