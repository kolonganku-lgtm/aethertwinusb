###### Class xyz.aethersx2.android.FloatSeekBarPreference (xyz.aethersx2.android.FloatSeekBarPreference)
.class public Lxyz/aethersx2/android/FloatSeekBarPreference;
.super Landroidx/preference/Preference;
.source "SourceFile"


# instance fields
.field public R:F

.field public S:F

.field public T:F

.field public U:F

.field public V:Ljava/lang/String;

.field public W:Landroidx/appcompat/widget/AppCompatSeekBar;

.field public X:Landroid/widget/TextView;

.field public Y:F


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .registers 7

    const/4 v0, 0x0

    const v1, 0x7f040330

    .line 1
    invoke-direct {p0, p1, p2, v1, v0}, Landroidx/preference/Preference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/4 v2, 0x0

    .line 2
    iput v2, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->R:F

    const/high16 v3, 0x3f800000    # 1.0f

    .line 3
    iput v3, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->S:F

    const v3, 0x3dcccccd    # 0.1f

    .line 4
    iput v3, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->T:F

    .line 5
    iput v2, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->U:F

    const-string v3, "%.1f"

    .line 6
    iput-object v3, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->V:Ljava/lang/String;

    .line 7
    iput v2, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->Y:F

    const v2, 0x7f0c0043

    .line 8
    iput v2, p0, Landroidx/preference/Preference;->J:I

    .line 9
    sget-object v2, Le3/c1;->a:[I

    invoke-virtual {p1, p2, v2, v1, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    const/4 p2, 0x3

    .line 10
    iget v1, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->R:F

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result p2

    iput p2, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->R:F

    const/4 p2, 0x2

    .line 11
    iget v1, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->S:F

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result p2

    iput p2, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->S:F

    const/4 p2, 0x1

    .line 12
    iget v1, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->T:F

    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result p2

    iput p2, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->T:F

    .line 13
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_49

    .line 14
    iput-object p2, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->V:Ljava/lang/String;

    .line 15
    :cond_49
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method


# virtual methods
.method public B(Ljava/lang/Object;)V
    .registers 3

    .line 1
    instance-of v0, p1, Ljava/lang/Float;

    if-eqz v0, :cond_b

    .line 2
    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    goto :goto_d

    .line 3
    :cond_b
    iget p1, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->U:F

    .line 4
    :goto_d
    invoke-virtual {p0, p1}, Landroidx/preference/Preference;->f(F)F

    move-result p1

    iput p1, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->Y:F

    return-void
.end method

.method public t(Lx0/h;)V
    .registers 6

    .line 1
    invoke-super {p0, p1}, Landroidx/preference/Preference;->t(Lx0/h;)V

    .line 2
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$b0;->d:Landroid/view/View;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/view/View;->setClickable(Z)V

    const v0, 0x7f0901d2

    .line 3
    invoke-virtual {p1, v0}, Lx0/h;->w(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroidx/appcompat/widget/AppCompatSeekBar;

    iput-object v0, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->W:Landroidx/appcompat/widget/AppCompatSeekBar;

    const v0, 0x7f0901d3

    .line 4
    invoke-virtual {p1, v0}, Lx0/h;->w(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    iput-object p1, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->X:Landroid/widget/TextView;

    .line 5
    iget-object p1, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->W:Landroidx/appcompat/widget/AppCompatSeekBar;

    iget v0, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->S:F

    iget v2, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->R:F

    sub-float/2addr v0, v2

    iget v2, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->T:F

    div-float/2addr v0, v2

    float-to-int v0, v0

    invoke-virtual {p1, v0}, Landroid/widget/SeekBar;->setMax(I)V

    .line 6
    iget-object p1, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->W:Landroidx/appcompat/widget/AppCompatSeekBar;

    iget v0, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->Y:F

    iget v2, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->R:F

    sub-float/2addr v0, v2

    iget v2, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->T:F

    div-float/2addr v0, v2

    float-to-int v0, v0

    invoke-virtual {p1, v0}, Landroid/widget/SeekBar;->setProgress(I)V

    .line 7
    iget-object p1, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->W:Landroidx/appcompat/widget/AppCompatSeekBar;

    invoke-virtual {p0}, Landroidx/preference/Preference;->n()Z

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/SeekBar;->setEnabled(Z)V

    .line 8
    iget-object p1, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->W:Landroidx/appcompat/widget/AppCompatSeekBar;

    new-instance v0, Lxyz/aethersx2/android/FloatSeekBarPreference$a;

    invoke-direct {v0, p0}, Lxyz/aethersx2/android/FloatSeekBarPreference$a;-><init>(Lxyz/aethersx2/android/FloatSeekBarPreference;)V

    invoke-virtual {p1, v0}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 9
    iget-object p1, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->X:Landroid/widget/TextView;

    iget-object v0, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->V:Ljava/lang/String;

    const/4 v2, 0x1

    new-array v2, v2, [Ljava/lang/Object;

    iget v3, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->Y:F

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    aput-object v3, v2, v1

    invoke-static {v0, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public v(Landroidx/preference/Preference;Z)V
    .registers 3

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/preference/Preference;->v(Landroidx/preference/Preference;Z)V

    .line 2
    iget-object p1, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->W:Landroidx/appcompat/widget/AppCompatSeekBar;

    if-eqz p1, :cond_e

    .line 3
    invoke-virtual {p0}, Landroidx/preference/Preference;->n()Z

    move-result p2

    invoke-virtual {p1, p2}, Landroid/widget/SeekBar;->setEnabled(Z)V

    :cond_e
    return-void
.end method

.method public x(Landroid/content/res/TypedArray;I)Ljava/lang/Object;
    .registers 4

    .line 1
    iget v0, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->U:F

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result p1

    iput p1, p0, Lxyz/aethersx2/android/FloatSeekBarPreference;->U:F

    .line 2
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    return-object p1
.end method

###### Class xyz.aethersx2.android.FloatSeekBarPreference.a (xyz.aethersx2.android.FloatSeekBarPreference$a)
.class public Lxyz/aethersx2/android/FloatSeekBarPreference$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/SeekBar$OnSeekBarChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lxyz/aethersx2/android/FloatSeekBarPreference;->t(Lx0/h;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lxyz/aethersx2/android/FloatSeekBarPreference;


# direct methods
.method public constructor <init>(Lxyz/aethersx2/android/FloatSeekBarPreference;)V
    .registers 2

    .line 1
    iput-object p1, p0, Lxyz/aethersx2/android/FloatSeekBarPreference$a;->a:Lxyz/aethersx2/android/FloatSeekBarPreference;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onProgressChanged(Landroid/widget/SeekBar;IZ)V
    .registers 8

    if-nez p3, :cond_3

    return-void

    .line 1
    :cond_3
    iget-object p1, p0, Lxyz/aethersx2/android/FloatSeekBarPreference$a;->a:Lxyz/aethersx2/android/FloatSeekBarPreference;

    .line 2
    iget-object p3, p1, Lxyz/aethersx2/android/FloatSeekBarPreference;->X:Landroid/widget/TextView;

    .line 3
    iget-object v0, p1, Lxyz/aethersx2/android/FloatSeekBarPreference;->V:Ljava/lang/String;

    const/4 v1, 0x1

    new-array v1, v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    int-to-float p2, p2

    .line 4
    iget v3, p1, Lxyz/aethersx2/android/FloatSeekBarPreference;->T:F

    mul-float/2addr p2, v3

    .line 5
    iget p1, p1, Lxyz/aethersx2/android/FloatSeekBarPreference;->R:F

    add-float/2addr p2, p1

    .line 6
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    aput-object p1, v1, v2

    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p3, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public onStartTrackingTouch(Landroid/widget/SeekBar;)V
    .registers 2

    return-void
.end method

.method public onStopTrackingTouch(Landroid/widget/SeekBar;)V
    .registers 5

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/FloatSeekBarPreference$a;->a:Lxyz/aethersx2/android/FloatSeekBarPreference;

    invoke-virtual {p1}, Landroid/widget/SeekBar;->getProgress()I

    move-result p1

    int-to-float p1, p1

    .line 2
    iget-object v1, p0, Lxyz/aethersx2/android/FloatSeekBarPreference$a;->a:Lxyz/aethersx2/android/FloatSeekBarPreference;

    .line 3
    iget v2, v1, Lxyz/aethersx2/android/FloatSeekBarPreference;->T:F

    mul-float/2addr p1, v2

    .line 4
    iget v1, v1, Lxyz/aethersx2/android/FloatSeekBarPreference;->R:F

    add-float/2addr p1, v1

    .line 5
    invoke-virtual {v0, p1}, Landroidx/preference/Preference;->D(F)Z

    return-void
.end method
