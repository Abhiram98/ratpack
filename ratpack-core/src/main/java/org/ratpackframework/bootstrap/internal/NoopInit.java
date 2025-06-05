package org.ratpackframework.bootstrap.internal;

import org.ratpackframework.Action;
import org.ratpackframework.bootstrap.RatpackServer;

public class NoopInit implements Action<RatpackServer> {

  @Override
  public void handle(RatpackServer event) {
  }

}
