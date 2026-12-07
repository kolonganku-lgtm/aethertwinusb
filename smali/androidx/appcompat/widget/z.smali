###### Class androidx.appcompat.widget.z (androidx.appcompat.widget.z)
.class public Landroidx/appcompat/widget/z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:Landroid/widget/TextView;

.field public final synthetic e:Landroid/graphics/Typeface;

.field public final synthetic f:I


# direct methods
.method public constructor <init>(Landroidx/appcompat/widget/y;Landroid/widget/TextView;Landroid/graphics/Typeface;I)V
    .registers 5

    .line 1
    iput-object p2, p0, Landroidx/appcompat/widget/z;->d:Landroid/widget/TextView;

    iput-object p3, p0, Landroidx/appcompat/widget/z;->e:Landroid/graphics/Typeface;

    iput p4, p0, Landroidx/appcompat/widget/z;->f:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 4

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/z;->d:Landroid/widget/TextView;

    iget-object v1, p0, Landroidx/appcompat/widget/z;->e:Landroid/graphics/Typeface;

    iget v2, p0, Landroidx/appcompat/widget/z;->f:I

    invoke-virtual {v0, v1, v2}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;I)V

    return-void
.end method
