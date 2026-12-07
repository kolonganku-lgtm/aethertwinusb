###### Class a2.a (a2.a)
.class public La2/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# instance fields
.field public final synthetic d:Lcom/google/android/material/navigation/NavigationView;


# direct methods
.method public constructor <init>(Lcom/google/android/material/navigation/NavigationView;)V
    .registers 2

    .line 1
    iput-object p1, p0, La2/a;->d:Lcom/google/android/material/navigation/NavigationView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onGlobalLayout()V
    .registers 6

    .line 1
    iget-object v0, p0, La2/a;->d:Lcom/google/android/material/navigation/NavigationView;

    .line 2
    iget-object v1, v0, Lcom/google/android/material/navigation/NavigationView;->m:[I

    .line 3
    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->getLocationOnScreen([I)V

    .line 4
    iget-object v0, p0, La2/a;->d:Lcom/google/android/material/navigation/NavigationView;

    .line 5
    iget-object v1, v0, Lcom/google/android/material/navigation/NavigationView;->m:[I

    const/4 v2, 0x1

    .line 6
    aget v1, v1, v2

    const/4 v3, 0x0

    if-nez v1, :cond_13

    move v1, v2

    goto :goto_14

    :cond_13
    move v1, v3

    .line 7
    :goto_14
    iget-object v0, v0, Lcom/google/android/material/navigation/NavigationView;->j:Lz1/h;

    .line 8
    iget-boolean v4, v0, Lz1/h;->s:Z

    if-eq v4, v1, :cond_1f

    .line 9
    iput-boolean v1, v0, Lz1/h;->s:Z

    .line 10
    invoke-virtual {v0}, Lz1/h;->o()V

    .line 11
    :cond_1f
    iget-object v0, p0, La2/a;->d:Lcom/google/android/material/navigation/NavigationView;

    invoke-virtual {v0, v1}, Lz1/k;->setDrawTopInsetForeground(Z)V

    .line 12
    iget-object v0, p0, La2/a;->d:Lcom/google/android/material/navigation/NavigationView;

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object v0

    .line 13
    :goto_2a
    instance-of v1, v0, Landroid/content/ContextWrapper;

    if-eqz v1, :cond_3c

    .line 14
    instance-of v1, v0, Landroid/app/Activity;

    if-eqz v1, :cond_35

    .line 15
    check-cast v0, Landroid/app/Activity;

    goto :goto_3d

    .line 16
    :cond_35
    check-cast v0, Landroid/content/ContextWrapper;

    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v0

    goto :goto_2a

    :cond_3c
    const/4 v0, 0x0

    :goto_3d
    if-eqz v0, :cond_71

    const v1, 0x1020002

    .line 17
    invoke-virtual {v0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v1

    iget-object v4, p0, La2/a;->d:Lcom/google/android/material/navigation/NavigationView;

    invoke-virtual {v4}, Landroid/widget/FrameLayout;->getHeight()I

    move-result v4

    if-ne v1, v4, :cond_54

    move v1, v2

    goto :goto_55

    :cond_54
    move v1, v3

    .line 18
    :goto_55
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getNavigationBarColor()I

    move-result v0

    invoke-static {v0}, Landroid/graphics/Color;->alpha(I)I

    move-result v0

    if-eqz v0, :cond_65

    move v0, v2

    goto :goto_66

    :cond_65
    move v0, v3

    .line 19
    :goto_66
    iget-object v4, p0, La2/a;->d:Lcom/google/android/material/navigation/NavigationView;

    if-eqz v1, :cond_6d

    if-eqz v0, :cond_6d

    goto :goto_6e

    :cond_6d
    move v2, v3

    :goto_6e
    invoke-virtual {v4, v2}, Lz1/k;->setDrawBottomInsetForeground(Z)V

    :cond_71
    return-void
.end method
