.class public final Ly0/d;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final c:LH/k;


# instance fields
.field public final a:Ly0/e;

.field public final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LH/k;

    .line 2
    .line 3
    const/16 v1, 0xd

    .line 4
    .line 5
    invoke-direct {v0, v1}, LH/k;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Ly0/d;->c:LH/k;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(Ly0/e;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly0/d;->a:Ly0/e;

    .line 5
    .line 6
    iput p2, p0, Ly0/d;->b:I

    .line 7
    .line 8
    return-void
.end method
