.class public final Lx/i;
.super Ljava/lang/Exception;
.source "SourceFile"


# instance fields
.field public final j:Lo/n;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lo/n;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 4
    iput-object p2, p0, Lx/i;->j:Lo/n;

    return-void
.end method

.method public constructor <init>(Lp/c;Lo/n;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    .line 2
    iput-object p2, p0, Lx/i;->j:Lo/n;

    return-void
.end method
