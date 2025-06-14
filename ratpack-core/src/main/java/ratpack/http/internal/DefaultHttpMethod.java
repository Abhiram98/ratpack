/*
 * Copyright 2013 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package ratpack.http.internal;

import ratpack.http.HttpMethod;

public class DefaultHttpMethod implements HttpMethod {

  private final String nettyMethod;

  public DefaultHttpMethod(String name) {
    this.nettyMethod = name;
  }

  public String getName() {
    return nettyMethod;
  }

  public boolean isPost() {
    return nettyMethod.equals("POST");
  }

  public boolean isGet() {
    return nettyMethod.equals("GET") || nettyMethod.equals("HEAD");
  }

  public boolean isHead() {
    return nettyMethod.equals("HEAD");
  }

  public boolean isPut() {
    return nettyMethod.equals("PUT");
  }

  public boolean isPatch() {
    return nettyMethod.equals("PATCH");
  }  

  public boolean isDelete() {
    return nettyMethod.equals("DELETE");
  }

  public boolean isOptions() {
    return nettyMethod.equals("OPTIONS");
  }

  public boolean name(String name) {
    if (name.equalsIgnoreCase("GET")) {
      return isGet();
    } else {
      return this.nettyMethod.equalsIgnoreCase(name);
    }
  }

  @Override
  public String toString() {
    return nettyMethod.toUpperCase();
  }
}
