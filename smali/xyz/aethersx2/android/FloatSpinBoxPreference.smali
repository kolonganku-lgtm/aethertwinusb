###### Class xyz.aethersx2.android.FloatSpinBoxPreference (xyz.aethersx2.android.FloatSpinBoxPreference)
.class public Lxyz/aethersx2/android/FloatSpinBoxPreference;
.super Landroidx/preference/Preference;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxyz/aethersx2/android/FloatSpinBoxPreference$a;
    }
.end annotation


# instance fields
.field public R:F

.field public S:F

.field public T:F

.field public U:F

.field public V:F

.field public W:Z

.field public X:Ljava/lang/String;

.field public Y:Landroid/widget/TextView;

.field public Z:Landroid/widget/CheckBox;

.field public a0:Landroid/widget/ImageButton;

.field public b0:Landroid/widget/ImageButton;

.field public c0:Ljava/lang/Float;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .registers 3

    const/4 v0, 0x0

    .line 22
    invoke-direct {p0, p1, v0}, Lxyz/aethersx2/android/FloatSpinBoxPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .registers 4

    const v0, 0x7f040150

    .line 21
    invoke-direct {p0, p1, p2, v0}, Lxyz/aethersx2/android/FloatSpinBoxPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .registers 5

    const/4 v0, 0x0

    .line 20
    invoke-direct {p0, p1, p2, p3, v0}, Lxyz/aethersx2/android/FloatSpinBoxPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .registers 8

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/preference/Preference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->R:F

    const/high16 v1, 0x3f800000    # 1.0f

    .line 3
    iput v1, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->S:F

    const v2, 0x3dcccccd    # 0.1f

    .line 4
    iput v2, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->T:F

    .line 5
    iput v0, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->U:F

    .line 6
    iput v1, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->V:F

    const/4 v1, 0x0

    .line 7
    iput-boolean v1, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->W:Z

    const-string v2, "%.1f"

    .line 8
    iput-object v2, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->X:Ljava/lang/String;

    .line 9
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    iput-object v0, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->c0:Ljava/lang/Float;

    const v0, 0x7f0c0044

    .line 10
    iput v0, p0, Landroidx/preference/Preference;->J:I

    .line 11
    sget-object v0, Le3/c1;->b:[I

    invoke-virtual {p1, p2, v0, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    const/4 p2, 0x3

    .line 12
    iget p3, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->R:F

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result p2

    iput p2, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->R:F

    const/4 p2, 0x2

    .line 13
    iget p3, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->S:F

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result p2

    iput p2, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->S:F

    const/4 p2, 0x1

    .line 14
    iget p3, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->T:F

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result p2

    iput p2, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->T:F

    const/4 p3, 0x4

    .line 15
    invoke-virtual {p1, p3, p2}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result p2

    iput p2, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->V:F

    const/4 p2, 0x5

    .line 16
    iget-boolean p3, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->W:Z

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    iput-boolean p2, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->W:Z

    .line 17
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_5e

    .line 18
    iput-object p2, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->X:Ljava/lang/String;

    .line 19
    :cond_5e
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method


# virtual methods
.method public B(Ljava/lang/Object;)V
    .registers 5

    .line 1
    instance-of v0, p1, Ljava/lang/Float;

    if-eqz v0, :cond_c

    move-object v1, p1

    check-cast v1, Ljava/lang/Float;

    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    move-result v1

    goto :goto_e

    :cond_c
    iget v1, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->U:F

    :goto_e
    iput v1, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->U:F

    .line 2
    iget-boolean v2, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->W:Z

    if-eqz v2, :cond_5a

    .line 3
    invoke-virtual {p0}, Landroidx/preference/Preference;->P()Z

    move-result p1

    const/4 v0, 0x0

    if-nez p1, :cond_1e

    .line 4
    iput-object v0, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->c0:Ljava/lang/Float;

    return-void

    .line 5
    :cond_1e
    :try_start_1e
    invoke-virtual {p0}, Landroidx/preference/Preference;->j()Lx0/e;

    move-result-object p1

    const v1, 0x7f7fffff    # Float.MAX_VALUE

    if-eqz p1, :cond_3a

    .line 6
    iget-object v2, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    .line 7
    invoke-virtual {p1, v2, v1}, Lx0/e;->a(Ljava/lang/String;F)F

    move-result p1

    cmpl-float v1, p1, v1

    if-nez v1, :cond_33

    move-object p1, v0

    goto :goto_37

    .line 8
    :cond_33
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    :goto_37
    iput-object p1, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->c0:Ljava/lang/Float;

    goto :goto_59

    .line 9
    :cond_3a
    iget-object p1, p0, Landroidx/preference/Preference;->e:Landroidx/preference/PreferenceManager;

    .line 10
    invoke-virtual {p1}, Landroidx/preference/PreferenceManager;->getSharedPreferences()Landroid/content/SharedPreferences;

    move-result-object p1

    .line 11
    iget-object v2, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    .line 12
    invoke-interface {p1, v2, v1}, Landroid/content/SharedPreferences;->getFloat(Ljava/lang/String;F)F

    move-result p1

    cmpl-float v1, p1, v1

    if-nez v1, :cond_4c

    move-object p1, v0

    goto :goto_50

    .line 13
    :cond_4c
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    :goto_50
    iput-object p1, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->c0:Ljava/lang/Float;
    :try_end_52
    .catch Ljava/lang/Exception; {:try_start_1e .. :try_end_52} :catch_53

    goto :goto_59

    :catch_53
    move-exception p1

    .line 14
    invoke-virtual {p1}, Ljava/lang/Exception;->printStackTrace()V

    .line 15
    iput-object v0, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->c0:Ljava/lang/Float;

    :goto_59
    return-void

    :cond_5a
    if-eqz v0, :cond_62

    .line 16
    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result v1

    .line 17
    :cond_62
    invoke-virtual {p0, v1}, Landroidx/preference/Preference;->f(F)F

    move-result p1

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    iput-object p1, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->c0:Ljava/lang/Float;

    return-void
.end method

.method public final R()V
    .registers 7

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->c0:Ljava/lang/Float;

    const/4 v1, 0x0

    if-eqz v0, :cond_3c

    .line 2
    iget-object v2, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->Y:Landroid/widget/TextView;

    iget-object v3, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->X:Ljava/lang/String;

    const/4 v4, 0x1

    new-array v4, v4, [Ljava/lang/Object;

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    iget v5, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->V:F

    mul-float/2addr v0, v5

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    aput-object v0, v4, v1

    invoke-static {v3, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 3
    iget-object v0, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->a0:Landroid/widget/ImageButton;

    invoke-virtual {p0}, Landroidx/preference/Preference;->n()Z

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/ImageButton;->setEnabled(Z)V

    .line 4
    iget-object v0, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->b0:Landroid/widget/ImageButton;

    invoke-virtual {p0}, Landroidx/preference/Preference;->n()Z

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/ImageButton;->setEnabled(Z)V

    .line 5
    iget-object v0, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->Y:Landroid/widget/TextView;

    invoke-virtual {p0}, Landroidx/preference/Preference;->n()Z

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setEnabled(Z)V

    goto :goto_53

    .line 6
    :cond_3c
    iget-object v0, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->Y:Landroid/widget/TextView;

    const v2, 0x7f10008f

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(I)V

    .line 7
    iget-object v0, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->a0:Landroid/widget/ImageButton;

    invoke-virtual {v0, v1}, Landroid/widget/ImageButton;->setEnabled(Z)V

    .line 8
    iget-object v0, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->b0:Landroid/widget/ImageButton;

    invoke-virtual {v0, v1}, Landroid/widget/ImageButton;->setEnabled(Z)V

    .line 9
    iget-object v0, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->Y:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setEnabled(Z)V

    :goto_53
    return-void
.end method

.method public t(Lx0/h;)V
    .registers 10

    .line 1
    invoke-super {p0, p1}, Landroidx/preference/Preference;->t(Lx0/h;)V

    .line 2
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$b0;->d:Landroid/view/View;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/view/View;->setClickable(Z)V

    const v0, 0x7f090082

    .line 3
    invoke-virtual {p1, v0}, Lx0/h;->w(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/CheckBox;

    iput-object v0, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->Z:Landroid/widget/CheckBox;

    if-eqz v0, :cond_3b

    .line 4
    iget-boolean v2, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->W:Z

    if-eqz v2, :cond_36

    .line 5
    iget-object v2, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->c0:Ljava/lang/Float;

    if-eqz v2, :cond_1f

    const/4 v1, 0x1

    :cond_1f
    invoke-virtual {v0, v1}, Landroid/widget/CheckBox;->setChecked(Z)V

    .line 6
    iget-object v0, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->Z:Landroid/widget/CheckBox;

    new-instance v1, Le3/n;

    invoke-direct {v1, p0}, Le3/n;-><init>(Lxyz/aethersx2/android/FloatSpinBoxPreference;)V

    invoke-virtual {v0, v1}, Landroid/widget/CheckBox;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 7
    iget-object v0, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->Z:Landroid/widget/CheckBox;

    invoke-virtual {p0}, Landroidx/preference/Preference;->n()Z

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/CheckBox;->setEnabled(Z)V

    goto :goto_3b

    :cond_36
    const/16 v1, 0x8

    .line 8
    invoke-virtual {v0, v1}, Landroid/widget/CheckBox;->setVisibility(I)V

    :cond_3b
    :goto_3b
    const v0, 0x7f09012c

    .line 9
    invoke-virtual {p1, v0}, Lx0/h;->w(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageButton;

    iput-object v0, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->a0:Landroid/widget/ImageButton;

    if-eqz v0, :cond_67

    .line 10
    new-instance v6, Lxyz/aethersx2/android/FloatSpinBoxPreference$a;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-direct {v6, p0, v1}, Lxyz/aethersx2/android/FloatSpinBoxPreference$a;-><init>(Lxyz/aethersx2/android/FloatSpinBoxPreference;F)V

    .line 11
    new-instance v7, Lxyz/aethersx2/android/g;

    const/16 v2, 0x3e8

    const/16 v3, 0x64

    move-object v1, v7

    move-object v4, v6

    move-object v5, v6

    invoke-direct/range {v1 .. v6}, Lxyz/aethersx2/android/g;-><init>(IILxyz/aethersx2/android/g$c;Lxyz/aethersx2/android/g$b;Lxyz/aethersx2/android/g$d;)V

    invoke-virtual {v0, v7}, Landroid/widget/ImageButton;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 12
    iget-object v0, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->a0:Landroid/widget/ImageButton;

    invoke-virtual {p0}, Landroidx/preference/Preference;->n()Z

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/ImageButton;->setEnabled(Z)V

    :cond_67
    const v0, 0x7f0900c5

    .line 13
    invoke-virtual {p1, v0}, Lx0/h;->w(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageButton;

    iput-object v0, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->b0:Landroid/widget/ImageButton;

    if-eqz v0, :cond_93

    .line 14
    new-instance v6, Lxyz/aethersx2/android/FloatSpinBoxPreference$a;

    const/high16 v1, -0x40800000    # -1.0f

    invoke-direct {v6, p0, v1}, Lxyz/aethersx2/android/FloatSpinBoxPreference$a;-><init>(Lxyz/aethersx2/android/FloatSpinBoxPreference;F)V

    .line 15
    new-instance v7, Lxyz/aethersx2/android/g;

    const/16 v2, 0x3e8

    const/16 v3, 0x64

    move-object v1, v7

    move-object v4, v6

    move-object v5, v6

    invoke-direct/range {v1 .. v6}, Lxyz/aethersx2/android/g;-><init>(IILxyz/aethersx2/android/g$c;Lxyz/aethersx2/android/g$b;Lxyz/aethersx2/android/g$d;)V

    invoke-virtual {v0, v7}, Landroid/widget/ImageButton;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 16
    iget-object v0, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->b0:Landroid/widget/ImageButton;

    invoke-virtual {p0}, Landroidx/preference/Preference;->n()Z

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/ImageButton;->setEnabled(Z)V

    :cond_93
    const v0, 0x7f090247

    .line 17
    invoke-virtual {p1, v0}, Lx0/h;->w(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    iput-object p1, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->Y:Landroid/widget/TextView;

    if-eqz p1, :cond_aa

    .line 18
    invoke-virtual {p0}, Landroidx/preference/Preference;->n()Z

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setEnabled(Z)V

    .line 19
    invoke-virtual {p0}, Lxyz/aethersx2/android/FloatSpinBoxPreference;->R()V

    :cond_aa
    return-void
.end method

.method public v(Landroidx/preference/Preference;Z)V
    .registers 3

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/preference/Preference;->v(Landroidx/preference/Preference;Z)V

    .line 2
    iget-object p1, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->a0:Landroid/widget/ImageButton;

    if-eqz p1, :cond_e

    .line 3
    invoke-virtual {p0}, Landroidx/preference/Preference;->n()Z

    move-result p2

    invoke-virtual {p1, p2}, Landroid/widget/ImageButton;->setEnabled(Z)V

    .line 4
    :cond_e
    iget-object p1, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->b0:Landroid/widget/ImageButton;

    if-eqz p1, :cond_19

    .line 5
    invoke-virtual {p0}, Landroidx/preference/Preference;->n()Z

    move-result p2

    invoke-virtual {p1, p2}, Landroid/widget/ImageButton;->setEnabled(Z)V

    .line 6
    :cond_19
    iget-object p1, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->Z:Landroid/widget/CheckBox;

    if-eqz p1, :cond_24

    .line 7
    invoke-virtual {p0}, Landroidx/preference/Preference;->n()Z

    move-result p2

    invoke-virtual {p1, p2}, Landroid/widget/CheckBox;->setEnabled(Z)V

    .line 8
    :cond_24
    iget-object p1, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->Y:Landroid/widget/TextView;

    if-eqz p1, :cond_2f

    .line 9
    invoke-virtual {p0}, Landroidx/preference/Preference;->n()Z

    move-result p2

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setEnabled(Z)V

    :cond_2f
    return-void
.end method

.method public x(Landroid/content/res/TypedArray;I)Ljava/lang/Object;
    .registers 4

    .line 1
    iget v0, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->U:F

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result p1

    iput p1, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->U:F

    .line 2
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    return-object p1
.end method

###### Class xyz.aethersx2.android.FloatSpinBoxPreference.a (xyz.aethersx2.android.FloatSpinBoxPreference$a)
.class public Lxyz/aethersx2/android/FloatSpinBoxPreference$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lxyz/aethersx2/android/g$c;
.implements Lxyz/aethersx2/android/g$b;
.implements Lxyz/aethersx2/android/g$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/FloatSpinBoxPreference;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final a:F

.field public final synthetic b:Lxyz/aethersx2/android/FloatSpinBoxPreference;


# direct methods
.method public constructor <init>(Lxyz/aethersx2/android/FloatSpinBoxPreference;F)V
    .registers 3

    .line 1
    iput-object p1, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference$a;->b:Lxyz/aethersx2/android/FloatSpinBoxPreference;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p2, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference$a;->a:F

    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;)V
    .registers 2

    .line 1
    invoke-virtual {p0}, Lxyz/aethersx2/android/FloatSpinBoxPreference$a;->d()V

    return-void
.end method

.method public b(Landroid/view/View;)V
    .registers 3

    .line 1
    iget-object p1, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference$a;->b:Lxyz/aethersx2/android/FloatSpinBoxPreference;

    .line 2
    iget-object v0, p1, Lxyz/aethersx2/android/FloatSpinBoxPreference;->c0:Ljava/lang/Float;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    .line 4
    invoke-virtual {p1, v0}, Landroidx/preference/Preference;->D(F)Z

    return-void
.end method

.method public c(Landroid/view/View;)V
    .registers 2

    .line 1
    invoke-virtual {p0}, Lxyz/aethersx2/android/FloatSpinBoxPreference$a;->d()V

    return-void
.end method

.method public final d()V
    .registers 5

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference$a;->b:Lxyz/aethersx2/android/FloatSpinBoxPreference;

    .line 2
    iget-object v0, v0, Lxyz/aethersx2/android/FloatSpinBoxPreference;->c0:Ljava/lang/Float;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    iget-object v1, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference$a;->b:Lxyz/aethersx2/android/FloatSpinBoxPreference;

    .line 4
    iget v2, v1, Lxyz/aethersx2/android/FloatSpinBoxPreference;->T:F

    .line 5
    iget v3, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference$a;->a:F

    mul-float/2addr v2, v3

    add-float/2addr v2, v0

    .line 6
    iget v0, v1, Lxyz/aethersx2/android/FloatSpinBoxPreference;->R:F

    cmpg-float v3, v2, v0

    if-gez v3, :cond_18

    :goto_16
    move v2, v0

    goto :goto_1f

    .line 7
    :cond_18
    iget v0, v1, Lxyz/aethersx2/android/FloatSpinBoxPreference;->S:F

    cmpl-float v3, v2, v0

    if-lez v3, :cond_1f

    goto :goto_16

    .line 8
    :cond_1f
    :goto_1f
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    .line 9
    iput-object v0, v1, Lxyz/aethersx2/android/FloatSpinBoxPreference;->c0:Ljava/lang/Float;

    .line 10
    iget-object v0, p0, Lxyz/aethersx2/android/FloatSpinBoxPreference$a;->b:Lxyz/aethersx2/android/FloatSpinBoxPreference;

    .line 11
    invoke-virtual {v0}, Lxyz/aethersx2/android/FloatSpinBoxPreference;->R()V

    return-void
.end method
