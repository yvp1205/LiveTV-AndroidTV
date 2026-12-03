.class public final Ll/q;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ll/o;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1e

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    sget v0, Ll/n;->q:I

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    sget v0, Ll/o;->b:I

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    new-instance v0, Ll/o;

    invoke-direct {v0, p0}, Ll/o;-><init>(Ll/q;)V

    iput-object v0, p0, Ll/q;->a:Ll/o;

    return-void
.end method

.method public constructor <init>(Landroid/view/WindowInsets;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    .line 3
    new-instance v0, Ll/n;

    invoke-direct {v0, p0, p1}, Ll/n;-><init>(Ll/q;Landroid/view/WindowInsets;)V

    iput-object v0, p0, Ll/q;->a:Ll/o;

    return-void

    :cond_0
    const/16 v1, 0x1d

    if-lt v0, v1, :cond_1

    .line 4
    new-instance v0, Ll/m;

    invoke-direct {v0, p0, p1}, Ll/m;-><init>(Ll/q;Landroid/view/WindowInsets;)V

    iput-object v0, p0, Ll/q;->a:Ll/o;

    return-void

    :cond_1
    const/16 v1, 0x1c

    if-lt v0, v1, :cond_2

    .line 5
    new-instance v0, Ll/l;

    invoke-direct {v0, p0, p1}, Ll/l;-><init>(Ll/q;Landroid/view/WindowInsets;)V

    iput-object v0, p0, Ll/q;->a:Ll/o;

    return-void

    .line 6
    :cond_2
    new-instance v0, Ll/k;

    invoke-direct {v0, p0, p1}, Ll/k;-><init>(Ll/q;Landroid/view/WindowInsets;)V

    iput-object v0, p0, Ll/q;->a:Ll/o;

    return-void
.end method

.method public static a(Landroid/view/View;Landroid/view/WindowInsets;)Ll/q;
    .locals 2

    .line 1
    new-instance v0, Ll/q;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-direct {v0, p1}, Ll/q;-><init>(Landroid/view/WindowInsets;)V

    .line 7
    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    sget p1, Ll/d;->a:I

    .line 18
    .line 19
    invoke-static {p0}, Ll/c;->a(Landroid/view/View;)Ll/q;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iget-object v1, v0, Ll/q;->a:Ll/o;

    .line 24
    .line 25
    invoke-virtual {v1, p1}, Ll/o;->o(Ll/q;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {v1, p0}, Ll/o;->d(Landroid/view/View;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    return-object v0
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    instance-of v0, p1, Ll/q;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_1
    check-cast p1, Ll/q;

    .line 12
    .line 13
    iget-object v0, p0, Ll/q;->a:Ll/o;

    .line 14
    .line 15
    iget-object p1, p1, Ll/q;->a:Ll/o;

    .line 16
    .line 17
    invoke-static {v0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public final hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Ll/q;->a:Ll/o;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-virtual {v0}, Ll/o;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method
