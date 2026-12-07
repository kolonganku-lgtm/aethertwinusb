###### Class xyz.aethersx2.android.IntSpinBoxPreference (xyz.aethersx2.android.IntSpinBoxPreference)
.class public Lxyz/aethersx2/android/IntSpinBoxPreference;
.super Landroidx/preference/Preference;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxyz/aethersx2/android/IntSpinBoxPreference$a;
    }
.end annotation


# instance fields
.field public R:I

.field public S:I

.field public T:I

.field public U:I

.field public V:Z

.field public W:Ljava/lang/String;

.field public X:Landroid/widget/TextView;

.field public Y:Landroid/widget/CheckBox;

.field public Z:Landroid/widget/ImageButton;

.field public a0:Landroid/widget/ImageButton;

.field public b0:Ljava/lang/Integer;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .registers 3

    const/4 v0, 0x0

    .line 20
    invoke-direct {p0, p1, v0}, Lxyz/aethersx2/android/IntSpinBoxPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .registers 4

    const v0, 0x7f040150

    .line 19
    invoke-direct {p0, p1, p2, v0}, Lxyz/aethersx2/android/IntSpinBoxPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .registers 5

    const/4 v0, 0x0

    .line 18
    invoke-direct {p0, p1, p2, p3, v0}, Lxyz/aethersx2/android/IntSpinBoxPreference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .registers 8

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/preference/Preference;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->R:I

    const/16 v1, 0x64

    .line 3
    iput v1, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->S:I

    const/4 v1, 0x1

    .line 4
    iput v1, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->T:I

    .line 5
    iput v0, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->U:I

    .line 6
    iput-boolean v0, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->V:Z

    const-string v2, "%d"

    .line 7
    iput-object v2, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->W:Ljava/lang/String;

    .line 8
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iput-object v2, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->b0:Ljava/lang/Integer;

    const v2, 0x7f0c004a

    .line 9
    iput v2, p0, Landroidx/preference/Preference;->J:I

    .line 10
    sget-object v2, Le3/c1;->c:[I

    invoke-virtual {p1, p2, v2, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    const/4 p2, 0x3

    .line 11
    iget p3, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->R:I

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->R:I

    const/4 p2, 0x2

    .line 12
    iget p3, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->S:I

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->S:I

    .line 13
    iget p2, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->T:I

    invoke-virtual {p1, v1, p2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->T:I

    const/4 p2, 0x4

    .line 14
    iget-boolean p3, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->V:Z

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p2

    iput-boolean p2, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->V:Z

    .line 15
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_51

    .line 16
    iput-object p2, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->W:Ljava/lang/String;

    .line 17
    :cond_51
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method


# virtual methods
.method public B(Ljava/lang/Object;)V
    .registers 5

    .line 1
    instance-of v0, p1, Ljava/lang/Integer;

    if-eqz v0, :cond_c

    move-object v1, p1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    goto :goto_e

    :cond_c
    iget v1, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->U:I

    :goto_e
    iput v1, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->U:I

    .line 2
    iget-boolean v2, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->V:Z

    if-eqz v2, :cond_55

    .line 3
    invoke-virtual {p0}, Landroidx/preference/Preference;->P()Z

    move-result p1

    const/4 v0, 0x0

    if-nez p1, :cond_1e

    .line 4
    iput-object v0, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->b0:Ljava/lang/Integer;

    return-void

    .line 5
    :cond_1e
    :try_start_1e
    invoke-virtual {p0}, Landroidx/preference/Preference;->j()Lx0/e;

    move-result-object p1

    const/high16 v1, -0x80000000

    if-eqz p1, :cond_37

    .line 6
    iget-object v2, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    .line 7
    invoke-virtual {p1, v2, v1}, Lx0/e;->b(Ljava/lang/String;I)I

    move-result p1

    if-ne p1, v1, :cond_30

    move-object p1, v0

    goto :goto_34

    .line 8
    :cond_30
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    :goto_34
    iput-object p1, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->b0:Ljava/lang/Integer;

    goto :goto_54

    .line 9
    :cond_37
    iget-object p1, p0, Landroidx/preference/Preference;->e:Landroidx/preference/PreferenceManager;

    .line 10
    invoke-virtual {p1}, Landroidx/preference/PreferenceManager;->getSharedPreferences()Landroid/content/SharedPreferences;

    move-result-object p1

    .line 11
    iget-object v2, p0, Landroidx/preference/Preference;->o:Ljava/lang/String;

    .line 12
    invoke-interface {p1, v2, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result p1

    if-ne p1, v1, :cond_47

    move-object p1, v0

    goto :goto_4b

    .line 13
    :cond_47
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    :goto_4b
    iput-object p1, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->b0:Ljava/lang/Integer;
    :try_end_4d
    .catch Ljava/lang/Exception; {:try_start_1e .. :try_end_4d} :catch_4e

    goto :goto_54

    :catch_4e
    move-exception p1

    .line 14
    invoke-virtual {p1}, Ljava/lang/Exception;->printStackTrace()V

    .line 15
    iput-object v0, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->b0:Ljava/lang/Integer;

    :goto_54
    return-void

    :cond_55
    if-eqz v0, :cond_5d

    .line 16
    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    .line 17
    :cond_5d
    invoke-virtual {p0, v1}, Landroidx/preference/Preference;->g(I)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->b0:Ljava/lang/Integer;

    return-void
.end method

.method public final R()V
    .registers 6

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->b0:Ljava/lang/Integer;

    const/4 v1, 0x0

    if-eqz v0, :cond_31

    .line 2
    iget-object v2, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->X:Landroid/widget/TextView;

    iget-object v3, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->W:Ljava/lang/String;

    const/4 v4, 0x1

    new-array v4, v4, [Ljava/lang/Object;

    aput-object v0, v4, v1

    invoke-static {v3, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 3
    iget-object v0, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->Z:Landroid/widget/ImageButton;

    invoke-virtual {p0}, Landroidx/preference/Preference;->n()Z

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/ImageButton;->setEnabled(Z)V

    .line 4
    iget-object v0, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->a0:Landroid/widget/ImageButton;

    invoke-virtual {p0}, Landroidx/preference/Preference;->n()Z

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/ImageButton;->setEnabled(Z)V

    .line 5
    iget-object v0, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->X:Landroid/widget/TextView;

    invoke-virtual {p0}, Landroidx/preference/Preference;->n()Z

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setEnabled(Z)V

    goto :goto_48

    .line 6
    :cond_31
    iget-object v0, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->X:Landroid/widget/TextView;

    const v2, 0x7f10008f

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(I)V

    .line 7
    iget-object v0, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->Z:Landroid/widget/ImageButton;

    invoke-virtual {v0, v1}, Landroid/widget/ImageButton;->setEnabled(Z)V

    .line 8
    iget-object v0, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->a0:Landroid/widget/ImageButton;

    invoke-virtual {v0, v1}, Landroid/widget/ImageButton;->setEnabled(Z)V

    .line 9
    iget-object v0, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->X:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setEnabled(Z)V

    :goto_48
    return-void
.end method

.method public t(Lx0/h;)V
    .registers 11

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

    iput-object v0, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->Y:Landroid/widget/CheckBox;

    const/4 v2, 0x1

    if-eqz v0, :cond_3c

    .line 4
    iget-boolean v3, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->V:Z

    if-eqz v3, :cond_37

    .line 5
    iget-object v3, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->b0:Ljava/lang/Integer;

    if-eqz v3, :cond_20

    move v1, v2

    :cond_20
    invoke-virtual {v0, v1}, Landroid/widget/CheckBox;->setChecked(Z)V

    .line 6
    iget-object v0, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->Y:Landroid/widget/CheckBox;

    new-instance v1, Le3/n;

    invoke-direct {v1, p0}, Le3/n;-><init>(Lxyz/aethersx2/android/IntSpinBoxPreference;)V

    invoke-virtual {v0, v1}, Landroid/widget/CheckBox;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 7
    iget-object v0, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->Y:Landroid/widget/CheckBox;

    invoke-virtual {p0}, Landroidx/preference/Preference;->n()Z

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/CheckBox;->setEnabled(Z)V

    goto :goto_3c

    :cond_37
    const/16 v1, 0x8

    .line 8
    invoke-virtual {v0, v1}, Landroid/widget/CheckBox;->setVisibility(I)V

    :cond_3c
    :goto_3c
    const v0, 0x7f09012c

    .line 9
    invoke-virtual {p1, v0}, Lx0/h;->w(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageButton;

    iput-object v0, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->Z:Landroid/widget/ImageButton;

    if-eqz v0, :cond_66

    .line 10
    new-instance v8, Lxyz/aethersx2/android/IntSpinBoxPreference$a;

    invoke-direct {v8, p0, v2}, Lxyz/aethersx2/android/IntSpinBoxPreference$a;-><init>(Lxyz/aethersx2/android/IntSpinBoxPreference;I)V

    .line 11
    new-instance v1, Lxyz/aethersx2/android/g;

    const/16 v4, 0x3e8

    const/16 v5, 0x64

    move-object v3, v1

    move-object v6, v8

    move-object v7, v8

    invoke-direct/range {v3 .. v8}, Lxyz/aethersx2/android/g;-><init>(IILxyz/aethersx2/android/g$c;Lxyz/aethersx2/android/g$b;Lxyz/aethersx2/android/g$d;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageButton;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 12
    iget-object v0, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->Z:Landroid/widget/ImageButton;

    invoke-virtual {p0}, Landroidx/preference/Preference;->n()Z

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/ImageButton;->setEnabled(Z)V

    :cond_66
    const v0, 0x7f0900c5

    .line 13
    invoke-virtual {p1, v0}, Lx0/h;->w(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageButton;

    iput-object v0, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->a0:Landroid/widget/ImageButton;

    if-eqz v0, :cond_91

    .line 14
    new-instance v6, Lxyz/aethersx2/android/IntSpinBoxPreference$a;

    const/4 v1, -0x1

    invoke-direct {v6, p0, v1}, Lxyz/aethersx2/android/IntSpinBoxPreference$a;-><init>(Lxyz/aethersx2/android/IntSpinBoxPreference;I)V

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
    iget-object v0, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->a0:Landroid/widget/ImageButton;

    invoke-virtual {p0}, Landroidx/preference/Preference;->n()Z

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/ImageButton;->setEnabled(Z)V

    :cond_91
    const v0, 0x7f090247

    .line 17
    invoke-virtual {p1, v0}, Lx0/h;->w(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    iput-object p1, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->X:Landroid/widget/TextView;

    if-eqz p1, :cond_a8

    .line 18
    invoke-virtual {p0}, Landroidx/preference/Preference;->n()Z

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setEnabled(Z)V

    .line 19
    invoke-virtual {p0}, Lxyz/aethersx2/android/IntSpinBoxPreference;->R()V

    :cond_a8
    return-void
.end method

.method public v(Landroidx/preference/Preference;Z)V
    .registers 3

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/preference/Preference;->v(Landroidx/preference/Preference;Z)V

    .line 2
    iget-object p1, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->Z:Landroid/widget/ImageButton;

    if-eqz p1, :cond_e

    .line 3
    invoke-virtual {p0}, Landroidx/preference/Preference;->n()Z

    move-result p2

    invoke-virtual {p1, p2}, Landroid/widget/ImageButton;->setEnabled(Z)V

    .line 4
    :cond_e
    iget-object p1, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->a0:Landroid/widget/ImageButton;

    if-eqz p1, :cond_19

    .line 5
    invoke-virtual {p0}, Landroidx/preference/Preference;->n()Z

    move-result p2

    invoke-virtual {p1, p2}, Landroid/widget/ImageButton;->setEnabled(Z)V

    .line 6
    :cond_19
    iget-object p1, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->Y:Landroid/widget/CheckBox;

    if-eqz p1, :cond_24

    .line 7
    invoke-virtual {p0}, Landroidx/preference/Preference;->n()Z

    move-result p2

    invoke-virtual {p1, p2}, Landroid/widget/CheckBox;->setEnabled(Z)V

    .line 8
    :cond_24
    iget-object p1, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->X:Landroid/widget/TextView;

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
    iget v0, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->U:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p1

    iput p1, p0, Lxyz/aethersx2/android/IntSpinBoxPreference;->U:I

    .line 2
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1
.end method

###### Class xyz.aethersx2.android.IntSpinBoxPreference.a (xyz.aethersx2.android.IntSpinBoxPreference$a)
.class public Lxyz/aethersx2/android/IntSpinBoxPreference$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lxyz/aethersx2/android/g$c;
.implements Lxyz/aethersx2/android/g$b;
.implements Lxyz/aethersx2/android/g$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxyz/aethersx2/android/IntSpinBoxPreference;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final a:I

.field public final synthetic b:Lxyz/aethersx2/android/IntSpinBoxPreference;


# direct methods
.method public constructor <init>(Lxyz/aethersx2/android/IntSpinBoxPreference;I)V
    .registers 3

    .line 1
    iput-object p1, p0, Lxyz/aethersx2/android/IntSpinBoxPreference$a;->b:Lxyz/aethersx2/android/IntSpinBoxPreference;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p2, p0, Lxyz/aethersx2/android/IntSpinBoxPreference$a;->a:I

    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;)V
    .registers 2

    .line 1
    invoke-virtual {p0}, Lxyz/aethersx2/android/IntSpinBoxPreference$a;->d()V

    return-void
.end method

.method public b(Landroid/view/View;)V
    .registers 3

    .line 1
    iget-object p1, p0, Lxyz/aethersx2/android/IntSpinBoxPreference$a;->b:Lxyz/aethersx2/android/IntSpinBoxPreference;

    .line 2
    iget-object v0, p1, Lxyz/aethersx2/android/IntSpinBoxPreference;->b0:Ljava/lang/Integer;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    .line 4
    invoke-virtual {p1, v0}, Landroidx/preference/Preference;->E(I)Z

    return-void
.end method

.method public c(Landroid/view/View;)V
    .registers 2

    .line 1
    invoke-virtual {p0}, Lxyz/aethersx2/android/IntSpinBoxPreference$a;->d()V

    return-void
.end method

.method public final d()V
    .registers 5

    .line 1
    iget-object v0, p0, Lxyz/aethersx2/android/IntSpinBoxPreference$a;->b:Lxyz/aethersx2/android/IntSpinBoxPreference;

    .line 2
    iget-object v0, v0, Lxyz/aethersx2/android/IntSpinBoxPreference;->b0:Ljava/lang/Integer;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    iget-object v1, p0, Lxyz/aethersx2/android/IntSpinBoxPreference$a;->b:Lxyz/aethersx2/android/IntSpinBoxPreference;

    .line 4
    iget v2, v1, Lxyz/aethersx2/android/IntSpinBoxPreference;->T:I

    .line 5
    iget v3, p0, Lxyz/aethersx2/android/IntSpinBoxPreference$a;->a:I

    mul-int/2addr v2, v3

    add-int/2addr v2, v0

    .line 6
    iget v0, v1, Lxyz/aethersx2/android/IntSpinBoxPreference;->R:I

    if-ge v2, v0, :cond_16

    :goto_14
    move v2, v0

    goto :goto_1b

    .line 7
    :cond_16
    iget v0, v1, Lxyz/aethersx2/android/IntSpinBoxPreference;->S:I

    if-le v2, v0, :cond_1b

    goto :goto_14

    .line 8
    :cond_1b
    :goto_1b
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    .line 9
    iput-object v0, v1, Lxyz/aethersx2/android/IntSpinBoxPreference;->b0:Ljava/lang/Integer;

    .line 10
    iget-object v0, p0, Lxyz/aethersx2/android/IntSpinBoxPreference$a;->b:Lxyz/aethersx2/android/IntSpinBoxPreference;

    .line 11
    invoke-virtual {v0}, Lxyz/aethersx2/android/IntSpinBoxPreference;->R()V

    return-void
.end method
