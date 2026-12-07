###### Class m1.e (m1.e)
.class public Lm1/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:Landroidx/appcompat/widget/ActionMenuView;

.field public final synthetic e:I

.field public final synthetic f:Z

.field public final synthetic g:Lcom/google/android/material/bottomappbar/BottomAppBar;


# direct methods
.method public constructor <init>(Lcom/google/android/material/bottomappbar/BottomAppBar;Landroidx/appcompat/widget/ActionMenuView;IZ)V
    .registers 5

    .line 1
    iput-object p1, p0, Lm1/e;->g:Lcom/google/android/material/bottomappbar/BottomAppBar;

    iput-object p2, p0, Lm1/e;->d:Landroidx/appcompat/widget/ActionMenuView;

    iput p3, p0, Lm1/e;->e:I

    iput-boolean p4, p0, Lm1/e;->f:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 5

    .line 1
    iget-object v0, p0, Lm1/e;->d:Landroidx/appcompat/widget/ActionMenuView;

    iget-object v1, p0, Lm1/e;->g:Lcom/google/android/material/bottomappbar/BottomAppBar;

    iget v2, p0, Lm1/e;->e:I

    iget-boolean v3, p0, Lm1/e;->f:Z

    .line 2
    invoke-virtual {v1, v0, v2, v3}, Lcom/google/android/material/bottomappbar/BottomAppBar;->C(Landroidx/appcompat/widget/ActionMenuView;IZ)I

    move-result v1

    int-to-float v1, v1

    .line 3
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->setTranslationX(F)V

    return-void
.end method
