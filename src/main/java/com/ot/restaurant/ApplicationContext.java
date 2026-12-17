package com.ot.restaurant;

import com.ot.restaurant.ioc.IoCContainer;

public class ApplicationContext {

  private String state = "";

  private final IoCContainer ioc = IoCContainer.getInstance();

  public ApplicationContext() {}

  public void setState(String state) {
    this.state = state;
  }

  public String getState() {
    return state;
  }

  public IoCContainer getIoc() {
    return ioc;
  }
}
