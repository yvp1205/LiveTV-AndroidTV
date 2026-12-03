.class public final LP1/z;
.super LE1/i;
.source "SourceFile"

# interfaces
.implements LD1/p;


# static fields
.field public static final l:LP1/z;

.field public static final m:LP1/z;

.field public static final n:LP1/z;


# instance fields
.field public final synthetic k:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LP1/z;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, v1, v2}, LP1/z;-><init>(II)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LP1/z;->l:LP1/z;

    .line 9
    .line 10
    new-instance v0, LP1/z;

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    invoke-direct {v0, v1, v2}, LP1/z;-><init>(II)V

    .line 14
    .line 15
    .line 16
    sput-object v0, LP1/z;->m:LP1/z;

    .line 17
    .line 18
    new-instance v0, LP1/z;

    .line 19
    .line 20
    const/4 v2, 0x2

    .line 21
    invoke-direct {v0, v1, v2}, LP1/z;-><init>(II)V

    .line 22
    .line 23
    .line 24
    sput-object v0, LP1/z;->n:LP1/z;

    .line 25
    .line 26
    return-void
.end method

.method public synthetic constructor <init>(II)V
    .locals 0

    .line 1
    iput p2, p0, LP1/z;->k:I

    invoke-direct {p0, p1}, LE1/i;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final g(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, LP1/z;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LP1/B;

    .line 7
    .line 8
    check-cast p2, Lw1/g;

    .line 9
    .line 10
    return-object p1

    .line 11
    :pswitch_0
    invoke-static {p1}, LB/z;->m(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    check-cast p2, Lw1/g;

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    return-object p1

    .line 18
    :pswitch_1
    check-cast p2, Lw1/g;

    .line 19
    .line 20
    return-object p1

    .line 21
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
