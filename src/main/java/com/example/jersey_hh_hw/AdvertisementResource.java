package com.example.jersey_hh_hw;

import com.example.jersey_hh_hw.dto.Advertisement;
import com.example.jersey_hh_hw.dto.AdvertisementCreationDto;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.net.URI;

@Component
@Path("/advertisement")
@Produces(MediaType.APPLICATION_JSON)
public class AdvertisementResource {
  private final AdvertisementService advertisementService;

  @Autowired
  public AdvertisementResource(AdvertisementService advertisementService) {
    this.advertisementService = advertisementService;
  }

  @GET
  @Path("/stat")
  public Response getAdvertisementStat() {
    return Response.ok(advertisementService.getAdvertisementStat()).build();
  }

  @GET
  @Path("/board")
  public Response getAllAd() {
    return Response.ok(advertisementService.getAllAd()).build();
  }

  @GET
  @Path("/{id}")
  public Response getById(@PathParam("id") Integer id) {
    return advertisementService.getById(id)
        .map(ad -> Response.ok(ad).build())
        .orElse(Response.status(Response.Status.NOT_FOUND).build());
  }

  @POST
  @Consumes(MediaType.APPLICATION_JSON)
  public Response addAdvertisement(@Valid AdvertisementCreationDto advertisementCreationDto) {
    Advertisement advertisement = advertisementService.addAdvertisement(advertisementCreationDto);
    return Response
        .created(URI.create("/advertisement/" + advertisement.getId()))
        .entity(advertisement)
        .build();
  }


  @DELETE
  @Path("/{id}")
  public Response deleteById(@PathParam("id") Integer id) {
    if (advertisementService.deleteById(id)) {
      return Response.noContent().build();
    } else {
      return Response.status(Response.Status.NOT_FOUND)
          .entity("{\"error\": \"Advertisement with id " + id + " not found\"}")
          .build();
    }
  }

  @DELETE
  public Response deleteAll() {
    advertisementService.deleteAll();
    return Response.noContent().build();
  }
}
