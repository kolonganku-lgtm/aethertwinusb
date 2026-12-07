###### Class androidx.viewpager2.adapter.b (androidx.viewpager2.adapter.b)
.class public Landroidx/viewpager2/adapter/b;
.super Landroidx/fragment/app/b0$k;
.source "SourceFile"


# instance fields
.field public final synthetic a:Landroidx/fragment/app/n;

.field public final synthetic b:Landroid/widget/FrameLayout;

.field public final synthetic c:Landroidx/viewpager2/adapter/FragmentStateAdapter;


# direct methods
.method public constructor <init>(Landroidx/viewpager2/adapter/FragmentStateAdapter;Landroidx/fragment/app/n;Landroid/widget/FrameLayout;)V
    .registers 4

    .line 1
    iput-object p1, p0, Landroidx/viewpager2/adapter/b;->c:Landroidx/viewpager2/adapter/FragmentStateAdapter;

    iput-object p2, p0, Landroidx/viewpager2/adapter/b;->a:Landroidx/fragment/app/n;

    iput-object p3, p0, Landroidx/viewpager2/adapter/b;->b:Landroid/widget/FrameLayout;

    invoke-direct {p0}, Landroidx/fragment/app/b0$k;-><init>()V

    return-void
.end method
