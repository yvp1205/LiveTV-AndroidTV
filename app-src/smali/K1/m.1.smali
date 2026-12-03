.class public final LK1/m;
.super LE1/i;
.source "SourceFile"

# interfaces
.implements LD1/p;


# static fields
.field public static final l:LK1/m;

.field public static final m:LK1/m;


# instance fields
.field public final synthetic k:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LK1/m;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, v1, v2}, LK1/m;-><init>(II)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LK1/m;->l:LK1/m;

    .line 9
    .line 10
    new-instance v0, LK1/m;

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    invoke-direct {v0, v1, v2}, LK1/m;-><init>(II)V

    .line 14
    .line 15
    .line 16
    sput-object v0, LK1/m;->m:LK1/m;

    .line 17
    .line 18
    return-void
.end method

.method public synthetic constructor <init>(II)V
    .locals 0

    .line 1
    iput p2, p0, LK1/m;->k:I

    invoke-direct {p0, p1}, LE1/i;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final g(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, LK1/m;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lw1/i;

    .line 7
    .line 8
    check-cast p2, Lw1/g;

    .line 9
    .line 10
    invoke-interface {p1, p2}, Lw1/i;->i(Lw1/i;)Lw1/i;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :pswitch_0
    check-cast p1, Ljava/lang/Boolean;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    check-cast p2, Lw1/g;

    .line 21
    .line 22
    return-object p1

    .line 23
    :pswitch_1
    check-cast p1, Lw1/i;

    .line 24
    .line 25
    check-cast p2, Lw1/g;

    .line 26
    .line 27
    invoke-interface {p1, p2}, Lw1/i;->i(Lw1/i;)Lw1/i;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    return-object p1

    .line 32
    nop

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
