.class public final LZ/e;
.super LZ/d;
.source "SourceFile"


# instance fields
.field public final b:Lr/o;

.field public final c:Lr/o;

.field public d:I

.field public e:Z

.field public f:Z

.field public g:I


# direct methods
.method public constructor <init>(LT/I;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, LZ/d;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lr/o;

    .line 5
    .line 6
    sget-object v0, Ls/o;->a:[B

    .line 7
    .line 8
    invoke-direct {p1, v0}, Lr/o;-><init>([B)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LZ/e;->b:Lr/o;

    .line 12
    .line 13
    new-instance p1, Lr/o;

    .line 14
    .line 15
    const/4 v0, 0x4

    .line 16
    invoke-direct {p1, v0}, Lr/o;-><init>(I)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LZ/e;->c:Lr/o;

    .line 20
    .line 21
    return-void
.end method
