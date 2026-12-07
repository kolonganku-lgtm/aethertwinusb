###### Class xyz.aethersx2.android.SetupWizardActivity (xyz.aethersx2.android.SetupWizardActivity)
.class public Lxyz/aethersx2/android/SetupWizardActivity;
.super Le3/k;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxyz/aethersx2/android/SetupWizardActivity$d;,
        Lxyz/aethersx2/android/SetupWizardActivity$b;,
        Lxyz/aethersx2/android/SetupWizardActivity$e;,
        Lxyz/aethersx2/android/SetupWizardActivity$c;,
        Lxyz/aethersx2/android/SetupWizardActivity$a;,
        Lxyz/aethersx2/android/SetupWizardActivity$f;
    }
.end annotation


# instance fields
.field public t:Landroidx/viewpager2/widget/ViewPager2;

.field public u:Landroidx/viewpager2/adapter/FragmentStateAdapter;


# direct methods
.method public constructor <init>()V
    .registers 1

    .line 1
    invoke-direct {p0}, Le3/k;-><init>()V

    return-void
.end method


# virtual methods
.method public onCreate(Landroid/os/Bundle;)V
    .registers 4

    const/4 p1, 0x0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/q;->onCreate(Landroid/os/Bundle;)V

    const p1, 0x7f0c0021

    .line 2
    invoke-virtual {p0, p1}, Le/e;->setContentView(I)V

    const p1, 0x7f09024a

    .line 3
    invoke-virtual {p0, p1}, Le/e;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroidx/viewpager2/widget/ViewPager2;

    iput-object p1, p0, Lxyz/aethersx2/android/SetupWizardActivity;->t:Landroidx/viewpager2/widget/ViewPager2;

    .line 4
    new-instance p1, Lxyz/aethersx2/android/SetupWizardActivity$d;

    invoke-direct {p1, p0, p0}, Lxyz/aethersx2/android/SetupWizardActivity$d;-><init>(Lxyz/aethersx2/android/SetupWizardActivity;Landroidx/fragment/app/q;)V

    iput-object p1, p0, Lxyz/aethersx2/android/SetupWizardActivity;->u:Landroidx/viewpager2/adapter/FragmentStateAdapter;

    .line 5
    iget-object p1, p0, Lxyz/aethersx2/android/SetupWizardActivity;->t:Landroidx/viewpager2/widget/ViewPager2;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroidx/viewpager2/widget/ViewPager2;->setUserInputEnabled(Z)V

    .line 6
    iget-object p1, p0, Lxyz/aethersx2/android/SetupWizardActivity;->t:Landroidx/viewpager2/widget/ViewPager2;

    iget-object v1, p0, Lxyz/aethersx2/android/SetupWizardActivity;->u:Landroidx/viewpager2/adapter/FragmentStateAdapter;

    invoke-virtual {p1, v1}, Landroidx/viewpager2/widget/ViewPager2;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$e;)V

    const p1, 0x7f09006a

    .line 7
    invoke-virtual {p0, p1}, Le/e;->findViewById(I)Landroid/view/View;

    move-result-object p1

    new-instance v1, Le3/f1;

    invoke-direct {v1, p0, v0}, Le3/f1;-><init>(Lxyz/aethersx2/android/SetupWizardActivity;I)V

    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const p1, 0x7f09018c

    .line 8
    invoke-virtual {p0, p1}, Le/e;->findViewById(I)Landroid/view/View;

    move-result-object p1

    new-instance v0, Le3/f1;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, Le3/f1;-><init>(Lxyz/aethersx2/android/SetupWizardActivity;I)V

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    invoke-virtual {p0}, Lxyz/aethersx2/android/SetupWizardActivity;->u()V

    return-void
.end method

.method public final u()V
    .registers 6

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/SetupWizardActivity;->t:Landroidx/viewpager2/widget/ViewPager2;

    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    move-result v0

    const v1, 0x7f0901aa

    .line 2
    invoke-virtual {p0, v1}, Le/e;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/ProgressBar;

    invoke-virtual {v1, v0}, Landroid/widget/ProgressBar;->setProgress(I)V

    const v1, 0x7f09006a

    .line 3
    invoke-virtual {p0, v1}, Le/e;->findViewById(I)Landroid/view/View;

    move-result-object v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-lez v0, :cond_1f

    move v4, v2

    goto :goto_20

    :cond_1f
    move v4, v3

    :goto_20
    invoke-virtual {v1, v4}, Landroid/view/View;->setEnabled(Z)V

    const/4 v1, 0x5

    if-ne v0, v1, :cond_27

    goto :goto_28

    :cond_27
    move v2, v3

    :goto_28
    const v0, 0x7f09018c

    .line 4
    invoke-virtual {p0, v0}, Le/e;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    if-eqz v2, :cond_37

    const v1, 0x7f100201

    goto :goto_3a

    :cond_37
    const v1, 0x7f100204

    :goto_3a
    invoke-virtual {v0, v1}, Landroid/widget/Button;->setText(I)V

    return-void
.end method

###### Class xyz.aethersx2.android.SetupWizardActivity.a (xyz.aethersx2.android.SetupWizardActivity$a)
.class public Lxyz/aethersx2/android/SetupWizardActivity$a;
.super Lxyz/aethersx2/android/SetupWizardActivity$f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/SetupWizardActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# direct methods
.method public constructor <init>()V
    .registers 2

    const v0, 0x7f0c003d

    .line 1
    invoke-direct {p0, v0}, Lxyz/aethersx2/android/SetupWizardActivity$f;-><init>(I)V

    return-void
.end method


# virtual methods
.method public O(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .registers 6

    .line 1
    iget p3, p0, Lxyz/aethersx2/android/SetupWizardActivity$f;->X:I

    invoke-virtual {p1, p3, p2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p1

    .line 2
    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object p2

    const-string p3, "faq.html"

    invoke-static {p2, p3}, Lxyz/aethersx2/android/NativeLibrary;->readPackageFileToString(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-nez p2, :cond_13

    return-object p1

    :cond_13
    const/high16 p3, 0x41200000    # 10.0f

    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/n;->z()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    const/4 v1, 0x1

    .line 4
    invoke-static {v1, p3, v0}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    const p3, 0x7f09021e

    .line 5
    invoke-virtual {p1, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/TextView;

    const/4 v0, 0x0

    .line 6
    invoke-static {p2, v0}, Landroid/text/Html;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    move-result-object p2

    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 7
    new-instance p2, Landroid/text/method/ScrollingMovementMethod;

    invoke-direct {p2}, Landroid/text/method/ScrollingMovementMethod;-><init>()V

    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 8
    invoke-virtual {p3, v1}, Landroid/widget/TextView;->setVerticalScrollBarEnabled(Z)V

    .line 9
    new-instance p2, Landroid/widget/Scroller;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v0

    invoke-direct {p2, v0}, Landroid/widget/Scroller;-><init>(Landroid/content/Context;)V

    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setScroller(Landroid/widget/Scroller;)V

    return-object p1
.end method

###### Class xyz.aethersx2.android.SetupWizardActivity.b (xyz.aethersx2.android.SetupWizardActivity$b)
.class public Lxyz/aethersx2/android/SetupWizardActivity$b;
.super Lxyz/aethersx2/android/SetupWizardActivity$f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/SetupWizardActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# direct methods
.method public constructor <init>()V
    .registers 2

    const v0, 0x7f0c003e

    .line 1
    invoke-direct {p0, v0}, Lxyz/aethersx2/android/SetupWizardActivity$f;-><init>(I)V

    return-void
.end method


# virtual methods
.method public O(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .registers 5

    .line 1
    iget p3, p0, Lxyz/aethersx2/android/SetupWizardActivity$f;->X:I

    invoke-virtual {p1, p3, p2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p1

    .line 2
    new-instance p2, Le3/n0;

    invoke-direct {p2}, Le3/n0;-><init>()V

    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/n;->l()Landroidx/fragment/app/b0;

    move-result-object p3

    .line 4
    new-instance v0, Landroidx/fragment/app/a;

    invoke-direct {v0, p3}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/b0;)V

    const p3, 0x7f0900fc

    .line 5
    invoke-virtual {v0, p3, p2}, Landroidx/fragment/app/j0;->g(ILandroidx/fragment/app/n;)Landroidx/fragment/app/j0;

    .line 6
    invoke-virtual {v0}, Landroidx/fragment/app/j0;->d()I

    return-object p1
.end method

###### Class xyz.aethersx2.android.SetupWizardActivity.c (xyz.aethersx2.android.SetupWizardActivity$c)
.class public Lxyz/aethersx2/android/SetupWizardActivity$c;
.super Lxyz/aethersx2/android/SetupWizardActivity$f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/SetupWizardActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# direct methods
.method public constructor <init>()V
    .registers 2

    const v0, 0x7f0c003b

    .line 1
    invoke-direct {p0, v0}, Lxyz/aethersx2/android/SetupWizardActivity$f;-><init>(I)V

    return-void
.end method


# virtual methods
.method public O(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .registers 5

    .line 1
    iget p3, p0, Lxyz/aethersx2/android/SetupWizardActivity$f;->X:I

    invoke-virtual {p1, p3, p2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p1

    .line 2
    new-instance p2, Lxyz/aethersx2/android/i$b;

    invoke-direct {p2}, Lxyz/aethersx2/android/i$b;-><init>()V

    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/n;->l()Landroidx/fragment/app/b0;

    move-result-object p3

    .line 4
    new-instance v0, Landroidx/fragment/app/a;

    invoke-direct {v0, p3}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/b0;)V

    const p3, 0x7f0900fc

    .line 5
    invoke-virtual {v0, p3, p2}, Landroidx/fragment/app/j0;->g(ILandroidx/fragment/app/n;)Landroidx/fragment/app/j0;

    .line 6
    invoke-virtual {v0}, Landroidx/fragment/app/j0;->d()I

    return-object p1
.end method

###### Class xyz.aethersx2.android.SetupWizardActivity.d (xyz.aethersx2.android.SetupWizardActivity$d)
.class public Lxyz/aethersx2/android/SetupWizardActivity$d;
.super Landroidx/viewpager2/adapter/FragmentStateAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/SetupWizardActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# direct methods
.method public constructor <init>(Lxyz/aethersx2/android/SetupWizardActivity;Landroidx/fragment/app/q;)V
    .registers 3

    .line 1
    invoke-virtual {p2}, Landroidx/fragment/app/q;->o()Landroidx/fragment/app/b0;

    move-result-object p1

    .line 2
    iget-object p2, p2, Landroidx/activity/ComponentActivity;->f:Landroidx/lifecycle/h;

    .line 3
    invoke-direct {p0, p1, p2}, Landroidx/viewpager2/adapter/FragmentStateAdapter;-><init>(Landroidx/fragment/app/b0;Landroidx/lifecycle/d;)V

    return-void
.end method


# virtual methods
.method public c()I
    .registers 2

    const/4 v0, 0x6

    return v0
.end method

.method public p(I)Landroidx/fragment/app/n;
    .registers 3

    if-eqz p1, :cond_38

    const/4 v0, 0x1

    if-eq p1, v0, :cond_32

    const/4 v0, 0x2

    if-eq p1, v0, :cond_2c

    const/4 v0, 0x3

    if-eq p1, v0, :cond_26

    const/4 v0, 0x4

    if-eq p1, v0, :cond_20

    const/4 v0, 0x5

    if-eq p1, v0, :cond_17

    .line 1
    new-instance p1, Landroidx/fragment/app/n;

    invoke-direct {p1}, Landroidx/fragment/app/n;-><init>()V

    return-object p1

    .line 2
    :cond_17
    new-instance p1, Lxyz/aethersx2/android/SetupWizardActivity$f;

    const v0, 0x7f0c003c

    invoke-direct {p1, v0}, Lxyz/aethersx2/android/SetupWizardActivity$f;-><init>(I)V

    return-object p1

    .line 3
    :cond_20
    new-instance p1, Lxyz/aethersx2/android/SetupWizardActivity$b;

    invoke-direct {p1}, Lxyz/aethersx2/android/SetupWizardActivity$b;-><init>()V

    return-object p1

    .line 4
    :cond_26
    new-instance p1, Lxyz/aethersx2/android/SetupWizardActivity$c;

    invoke-direct {p1}, Lxyz/aethersx2/android/SetupWizardActivity$c;-><init>()V

    return-object p1

    .line 5
    :cond_2c
    new-instance p1, Lxyz/aethersx2/android/SetupWizardActivity$e;

    invoke-direct {p1}, Lxyz/aethersx2/android/SetupWizardActivity$e;-><init>()V

    return-object p1

    .line 6
    :cond_32
    new-instance p1, Lxyz/aethersx2/android/SetupWizardActivity$a;

    invoke-direct {p1}, Lxyz/aethersx2/android/SetupWizardActivity$a;-><init>()V

    return-object p1

    .line 7
    :cond_38
    new-instance p1, Lxyz/aethersx2/android/SetupWizardActivity$f;

    const v0, 0x7f0c0040

    invoke-direct {p1, v0}, Lxyz/aethersx2/android/SetupWizardActivity$f;-><init>(I)V

    return-object p1
.end method

###### Class xyz.aethersx2.android.SetupWizardActivity.e (xyz.aethersx2.android.SetupWizardActivity$e)
.class public Lxyz/aethersx2/android/SetupWizardActivity$e;
.super Lxyz/aethersx2/android/SetupWizardActivity$f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/SetupWizardActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxyz/aethersx2/android/SetupWizardActivity$e$a;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .registers 2

    const v0, 0x7f0c003f

    .line 1
    invoke-direct {p0, v0}, Lxyz/aethersx2/android/SetupWizardActivity$f;-><init>(I)V

    return-void
.end method


# virtual methods
.method public O(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .registers 5

    .line 1
    iget p3, p0, Lxyz/aethersx2/android/SetupWizardActivity$f;->X:I

    invoke-virtual {p1, p3, p2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p1

    .line 2
    new-instance p2, Lxyz/aethersx2/android/SetupWizardActivity$e$a;

    invoke-direct {p2}, Lxyz/aethersx2/android/SetupWizardActivity$e$a;-><init>()V

    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/n;->l()Landroidx/fragment/app/b0;

    move-result-object p3

    .line 4
    new-instance v0, Landroidx/fragment/app/a;

    invoke-direct {v0, p3}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/b0;)V

    const p3, 0x7f0900fc

    .line 5
    invoke-virtual {v0, p3, p2}, Landroidx/fragment/app/j0;->g(ILandroidx/fragment/app/n;)Landroidx/fragment/app/j0;

    .line 6
    invoke-virtual {v0}, Landroidx/fragment/app/j0;->d()I

    return-object p1
.end method

###### Class xyz.aethersx2.android.SetupWizardActivity.e.a (xyz.aethersx2.android.SetupWizardActivity$e$a)
.class public Lxyz/aethersx2/android/SetupWizardActivity$e$a;
.super Landroidx/preference/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/SetupWizardActivity$e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public f0:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lxyz/aethersx2/android/RadioButtonPreference;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .registers 2

    .line 1
    invoke-direct {p0}, Landroidx/preference/b;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lxyz/aethersx2/android/SetupWizardActivity$e$a;->f0:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public s0(Landroid/os/Bundle;Ljava/lang/String;)V
    .registers 16

    .line 1
    iget-object p1, p0, Landroidx/preference/b;->Y:Landroidx/preference/PreferenceManager;

    .line 2
    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroidx/preference/PreferenceManager;->createPreferenceScreen(Landroid/content/Context;)Landroidx/preference/PreferenceScreen;

    move-result-object p1

    .line 3
    invoke-virtual {p0, p1}, Landroidx/preference/b;->t0(Landroidx/preference/PreferenceScreen;)V

    .line 4
    iget-object p1, p0, Landroidx/preference/b;->Y:Landroidx/preference/PreferenceManager;

    .line 5
    invoke-virtual {p1}, Landroidx/preference/PreferenceManager;->getSharedPreferences()Landroid/content/SharedPreferences;

    move-result-object p1

    const-string p2, "safe"

    const-string v0, "UI/PerformancePreset"

    invoke-interface {p1, v0, p2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const v0, 0x7f100209

    .line 6
    invoke-virtual {p0, v0}, Landroidx/fragment/app/n;->D(I)Ljava/lang/String;

    move-result-object v0

    const v1, 0x7f10020a

    invoke-virtual {p0, v1}, Landroidx/fragment/app/n;->D(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    const/4 v2, 0x0

    invoke-virtual {p0, v0, v1, v2, p2}, Lxyz/aethersx2/android/SetupWizardActivity$e$a;->w0(Ljava/lang/String;Ljava/lang/String;ZZ)V

    const p2, 0x7f100205

    .line 7
    invoke-virtual {p0, p2}, Landroidx/fragment/app/n;->D(I)Ljava/lang/String;

    move-result-object p2

    const v0, 0x7f100206

    invoke-virtual {p0, v0}, Landroidx/fragment/app/n;->D(I)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    const-string v3, "unsafe"

    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    invoke-virtual {p0, p2, v0, v1, p1}, Lxyz/aethersx2/android/SetupWizardActivity$e$a;->w0(Ljava/lang/String;Ljava/lang/String;ZZ)V

    const p1, 0x7f10016c

    const p2, 0x7f1001b6

    .line 8
    new-instance v0, Landroidx/preference/CheckBoxPreference;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v1

    const/4 v3, 0x0

    .line 9
    invoke-direct {v0, v1, v3}, Landroidx/preference/CheckBoxPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 10
    iget-object v1, v0, Landroidx/preference/Preference;->d:Landroid/content/Context;

    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroidx/preference/Preference;->N(Ljava/lang/CharSequence;)V

    const-string p1, "UI/ExpandToCutout"

    .line 11
    invoke-virtual {v0, p1}, Landroidx/preference/Preference;->J(Ljava/lang/String;)V

    .line 12
    iget-object p1, v0, Landroidx/preference/Preference;->d:Landroid/content/Context;

    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroidx/preference/Preference;->L(Ljava/lang/CharSequence;)V

    .line 13
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 14
    iput-object p1, v0, Landroidx/preference/Preference;->x:Ljava/lang/Object;

    .line 15
    invoke-virtual {v0, v2}, Landroidx/preference/Preference;->I(Z)V

    .line 16
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroidx/preference/PreferenceGroup;->R(Landroidx/preference/Preference;)Z

    const v2, 0x7f100163

    const v5, 0x7f030008

    const v6, 0x7f030009

    const-string v3, "UI/EmulationActivityOrientation"

    const-string v4, "unspecified"

    move-object v1, p0

    .line 17
    invoke-virtual/range {v1 .. v6}, Lxyz/aethersx2/android/SetupWizardActivity$e$a;->v0(ILjava/lang/String;Ljava/lang/String;II)V

    const v8, 0x7f100134

    const v11, 0x7f030011

    const v12, 0x7f030012

    const-string v9, "EmuCore/GS/AspectRatio"

    const-string v10, "4:3"

    move-object v7, p0

    .line 18
    invoke-virtual/range {v7 .. v12}, Lxyz/aethersx2/android/SetupWizardActivity$e$a;->v0(ILjava/lang/String;Ljava/lang/String;II)V

    const v1, 0x7f1001eb

    const v4, 0x7f030039

    const v5, 0x7f03003a

    const-string v2, "UI/Language"

    const-string v3, "none"

    move-object v0, p0

    .line 19
    invoke-virtual/range {v0 .. v5}, Lxyz/aethersx2/android/SetupWizardActivity$e$a;->v0(ILjava/lang/String;Ljava/lang/String;II)V

    const v7, 0x7f1001de

    const v10, 0x7f030044

    const v11, 0x7f030045

    const-string v8, "UI/Theme"

    const-string v9, "follow_system"

    move-object v6, p0

    .line 20
    invoke-virtual/range {v6 .. v11}, Lxyz/aethersx2/android/SetupWizardActivity$e$a;->v0(ILjava/lang/String;Ljava/lang/String;II)V

    return-void
.end method

.method public final v0(ILjava/lang/String;Ljava/lang/String;II)V
    .registers 9

    .line 1
    new-instance v0, Landroidx/preference/ListPreference;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v1

    const/4 v2, 0x0

    .line 2
    invoke-direct {v0, v1, v2}, Landroidx/preference/ListPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 3
    iget-object v1, v0, Landroidx/preference/Preference;->d:Landroid/content/Context;

    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroidx/preference/Preference;->N(Ljava/lang/CharSequence;)V

    .line 4
    invoke-virtual {v0, p2}, Landroidx/preference/Preference;->J(Ljava/lang/String;)V

    .line 5
    iget-object p1, v0, Landroidx/preference/Preference;->d:Landroid/content/Context;

    .line 6
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1, p4}, Landroid/content/res/Resources;->getTextArray(I)[Ljava/lang/CharSequence;

    move-result-object p1

    .line 7
    iput-object p1, v0, Landroidx/preference/ListPreference;->X:[Ljava/lang/CharSequence;

    .line 8
    iget-object p1, v0, Landroidx/preference/Preference;->d:Landroid/content/Context;

    .line 9
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1, p5}, Landroid/content/res/Resources;->getTextArray(I)[Ljava/lang/CharSequence;

    move-result-object p1

    .line 10
    iput-object p1, v0, Landroidx/preference/ListPreference;->Y:[Ljava/lang/CharSequence;

    .line 11
    iput-object p3, v0, Landroidx/preference/Preference;->x:Ljava/lang/Object;

    .line 12
    invoke-static {}, Landroidx/preference/ListPreference$b;->b()Landroidx/preference/ListPreference$b;

    move-result-object p1

    .line 13
    iput-object p1, v0, Landroidx/preference/Preference;->P:Landroidx/preference/Preference$g;

    .line 14
    invoke-virtual {v0}, Landroidx/preference/Preference;->o()V

    const/4 p1, 0x0

    .line 15
    invoke-virtual {v0, p1}, Landroidx/preference/Preference;->I(Z)V

    .line 16
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroidx/preference/PreferenceGroup;->R(Landroidx/preference/Preference;)Z

    return-void
.end method

.method public final w0(Ljava/lang/String;Ljava/lang/String;ZZ)V
    .registers 8

    .line 1
    new-instance v0, Lxyz/aethersx2/android/RadioButtonPreference;

    invoke-virtual {p0}, Landroidx/fragment/app/n;->m()Landroid/content/Context;

    move-result-object v1

    const/4 v2, 0x0

    .line 2
    invoke-direct {v0, v1, v2}, Lxyz/aethersx2/android/RadioButtonPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 3
    invoke-virtual {v0, p1}, Landroidx/preference/Preference;->N(Ljava/lang/CharSequence;)V

    .line 4
    invoke-virtual {v0, p2}, Landroidx/preference/Preference;->L(Ljava/lang/CharSequence;)V

    const/4 p1, 0x0

    .line 5
    invoke-virtual {v0, p1}, Landroidx/preference/Preference;->I(Z)V

    .line 6
    invoke-virtual {v0, p4}, Landroidx/preference/TwoStatePreference;->R(Z)V

    .line 7
    new-instance p1, Le3/g1;

    invoke-direct {p1, p0, p3}, Le3/g1;-><init>(Lxyz/aethersx2/android/SetupWizardActivity$e$a;Z)V

    .line 8
    iput-object p1, v0, Landroidx/preference/Preference;->i:Landroidx/preference/Preference$e;

    .line 9
    invoke-virtual {p0}, Landroidx/preference/b;->r0()Landroidx/preference/PreferenceScreen;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroidx/preference/PreferenceGroup;->R(Landroidx/preference/Preference;)Z

    .line 10
    iget-object p1, p0, Lxyz/aethersx2/android/SetupWizardActivity$e$a;->f0:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

###### Class e3.g1 (e3.g1)
.class public final synthetic Le3/g1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/preference/Preference$e;


# instance fields
.field public final synthetic a:Lxyz/aethersx2/android/SetupWizardActivity$e$a;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Lxyz/aethersx2/android/SetupWizardActivity$e$a;Z)V
    .registers 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/g1;->a:Lxyz/aethersx2/android/SetupWizardActivity$e$a;

    iput-boolean p2, p0, Le3/g1;->b:Z

    return-void
.end method


# virtual methods
.method public final b(Landroidx/preference/Preference;)Z
    .registers 6

    iget-object v0, p0, Le3/g1;->a:Lxyz/aethersx2/android/SetupWizardActivity$e$a;

    iget-boolean v1, p0, Le3/g1;->b:Z

    .line 1
    iget-object v0, v0, Lxyz/aethersx2/android/SetupWizardActivity$e$a;->f0:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_a
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1e

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/preference/CheckBoxPreference;

    if-ne v2, p1, :cond_19

    goto :goto_a

    :cond_19
    const/4 v3, 0x0

    .line 2
    invoke-virtual {v2, v3}, Landroidx/preference/TwoStatePreference;->R(Z)V

    goto :goto_a

    .line 3
    :cond_1e
    invoke-static {v1}, Lxyz/aethersx2/android/NativeLibrary;->setDefaultSettings(Z)V

    const/4 p1, 0x1

    return p1
.end method

###### Class xyz.aethersx2.android.SetupWizardActivity.f (xyz.aethersx2.android.SetupWizardActivity$f)
.class public Lxyz/aethersx2/android/SetupWizardActivity$f;
.super Landroidx/fragment/app/n;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/SetupWizardActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "f"
.end annotation


# instance fields
.field public X:I


# direct methods
.method public constructor <init>(I)V
    .registers 2

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/n;-><init>()V

    .line 2
    iput p1, p0, Lxyz/aethersx2/android/SetupWizardActivity$f;->X:I

    return-void
.end method


# virtual methods
.method public O(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .registers 4

    .line 1
    iget p3, p0, Lxyz/aethersx2/android/SetupWizardActivity$f;->X:I

    invoke-virtual {p1, p3, p2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

###### Class e3.f1 (e3.f1)
.class public final synthetic Le3/f1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Lxyz/aethersx2/android/SetupWizardActivity;


# direct methods
.method public synthetic constructor <init>(Lxyz/aethersx2/android/SetupWizardActivity;I)V
    .registers 3

    iput p2, p0, Le3/f1;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le3/f1;->e:Lxyz/aethersx2/android/SetupWizardActivity;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .registers 4

    iget p1, p0, Le3/f1;->d:I

    packed-switch p1, :pswitch_data_36

    goto :goto_17

    :pswitch_6
    iget-object p1, p0, Le3/f1;->e:Lxyz/aethersx2/android/SetupWizardActivity;

    .line 1
    iget-object v0, p1, Lxyz/aethersx2/android/SetupWizardActivity;->t:Landroidx/viewpager2/widget/ViewPager2;

    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    invoke-virtual {v0, v1}, Landroidx/viewpager2/widget/ViewPager2;->setCurrentItem(I)V

    .line 2
    invoke-virtual {p1}, Lxyz/aethersx2/android/SetupWizardActivity;->u()V

    return-void

    .line 3
    :goto_17
    iget-object p1, p0, Le3/f1;->e:Lxyz/aethersx2/android/SetupWizardActivity;

    .line 4
    iget-object v0, p1, Lxyz/aethersx2/android/SetupWizardActivity;->t:Landroidx/viewpager2/widget/ViewPager2;

    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    move-result v0

    const/4 v1, 0x5

    if-ne v0, v1, :cond_26

    .line 5
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    goto :goto_34

    .line 6
    :cond_26
    iget-object v0, p1, Lxyz/aethersx2/android/SetupWizardActivity;->t:Landroidx/viewpager2/widget/ViewPager2;

    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    move-result v1

    add-int/lit8 v1, v1, 0x1

    invoke-virtual {v0, v1}, Landroidx/viewpager2/widget/ViewPager2;->setCurrentItem(I)V

    .line 7
    invoke-virtual {p1}, Lxyz/aethersx2/android/SetupWizardActivity;->u()V

    :goto_34
    return-void

    nop

    :pswitch_data_36
    .packed-switch 0x0
        :pswitch_6
    .end packed-switch
.end method
